package com.rindra.hotel.entity;

import java.time.Instant;

public record Booking(
        String name,
        String phoneNumber,
        String eMail,
        int room,
        String roomDescription,
        Instant reservationDate
) {
}
