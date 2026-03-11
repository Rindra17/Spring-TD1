package com.rindra.hotel.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record Booking(
        String name,
        String phoneNumber,
        String email,

        @NotNull(message = "room must be filled")
        Integer room,
        String roomDescription,

        @NotNull(message = "bookingDate must be filled")
        @JsonFormat(pattern = "dd/MM/yyyy")
        LocalDate bookingDate
) {
}
