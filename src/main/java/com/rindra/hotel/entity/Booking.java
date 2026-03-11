package com.rindra.hotel.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.jetbrains.annotations.NotNull;

import java.time.LocalDate;

public record Booking(
        String name,
        String phoneNumber,
        String email,
        int room,
        String roomDescription,

        @NotNull
        @JsonFormat(pattern = "dd/MM/yyyy")
        LocalDate bookingDate
) {
}
