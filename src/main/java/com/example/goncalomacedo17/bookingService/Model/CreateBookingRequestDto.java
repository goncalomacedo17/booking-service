package com.example.goncalomacedo17.bookingService.Model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateBookingRequestDto {

    private Long userId;
    private Long eventId;
    private Long ticketCount;
}
