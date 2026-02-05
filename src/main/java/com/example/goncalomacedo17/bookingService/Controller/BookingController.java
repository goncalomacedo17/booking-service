package com.example.goncalomacedo17.bookingService.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.goncalomacedo17.bookingService.Model.BookingResponseDto;
import com.example.goncalomacedo17.bookingService.Model.CreateBookingRequestDto;
import com.example.goncalomacedo17.bookingService.Service.BookingService;


import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/booking")
public class BookingController {

    private final BookingService bookingService;

    @PostMapping(consumes = "application/json", produces = "application/json")
    public BookingResponseDto createBooking(@RequestBody CreateBookingRequestDto request) {
        
        return bookingService.createBooking(request);
    }
    

}
