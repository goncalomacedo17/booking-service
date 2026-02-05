package com.example.goncalomacedo17.bookingService.Service;

import java.math.BigDecimal;
import java.util.Optional;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.example.goncalomacedo17.bookingService.Client.InventoryServiceClient;
import com.example.goncalomacedo17.bookingService.Client.Model.InventoryResponse;
import com.example.goncalomacedo17.bookingService.Domain.Customer;
import com.example.goncalomacedo17.bookingService.Event.BookingEvent;
import com.example.goncalomacedo17.bookingService.Model.BookingResponseDto;
import com.example.goncalomacedo17.bookingService.Model.CreateBookingRequestDto;
import com.example.goncalomacedo17.bookingService.Repository.CustomerRepository;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class BookingService {
    
    private final CustomerRepository customerRepository;
    private final InventoryServiceClient inventoryServiceClient;
    private final KafkaTemplate<String, BookingEvent> kafkaTemplate;

    public BookingResponseDto createBooking(CreateBookingRequestDto request) {
        Optional<Customer> customer = customerRepository.findById(request.getUserId());

        if(!customer.isPresent()){
            log.error("Customer with id {} not found.", request.getUserId());
            throw new RuntimeException("User not found.");
        }

        InventoryResponse inventoryResponse = inventoryServiceClient.getInventory(request.getEventId());

        if(!(inventoryResponse.getLeftCapacity() >= request.getTicketCount())){
            log.error("Not enough available tickets for event {} ", inventoryResponse.getName());
            throw new RuntimeException("Not enough tickets available.");
        }


        //create booking
        BookingEvent bookingEvent = createBookingEvent(request, customer.get(), inventoryResponse);

        //send booking event to Order service on kafka topic
        kafkaTemplate.send("booking", bookingEvent);
        log.info("Booking sent to Kafka: {} ", bookingEvent);

        return BookingResponseDto.builder()
            .ticketCount(bookingEvent.getTicketCount())
            .totalPrice(bookingEvent.getTotalPrice())
            .userId(bookingEvent.getUserId())
            .eventId(bookingEvent.getEventId())
            .build();
    }

    private BookingEvent createBookingEvent(CreateBookingRequestDto request, Customer customer,
            InventoryResponse inventoryResponse) {
        
                return BookingEvent.builder()
                    .eventId(inventoryResponse.getEventId())
                    .ticketCount(request.getTicketCount())
                    .userId(customer.getId())
                    .totalPrice(inventoryResponse.getTicketPrice().multiply(BigDecimal.valueOf(request.getTicketCount())))
                    .build();
    }

}
