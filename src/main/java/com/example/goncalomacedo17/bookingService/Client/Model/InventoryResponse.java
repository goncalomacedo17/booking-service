package com.example.goncalomacedo17.bookingService.Client.Model;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InventoryResponse {

    private Long eventId;
    private String name;
    private Long totalCapacity;
    private Long leftCapacity;
    private VenueResponse venue;
    private BigDecimal ticketPrice;

}
