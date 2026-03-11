package com.rindra.hotel.service;

import com.rindra.hotel.entity.Booking;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class BookingService {
    private final List<Booking> bookings = new ArrayList<>();

    public List<Booking> getAllBookings() {
        return bookings;
    }

    public void addBooking(Booking booking) {
        boolean isTaken = false;

        for (Booking r : bookings) {
            if ((Objects.equals(r.room(), booking.room()))
                    && r.bookingDate().equals(booking.bookingDate())) {
                isTaken = true;
                break;
            }
        }
        if (!(booking.room() >= 1 && booking.room() <= 9)) {
            throw new IllegalArgumentException("room must be between 1 and 9");
        }
        if (isTaken) {
            throw new IllegalStateException("Cannot add booking with taken room or reservation date");
        }
        bookings.add(booking);
    }
}
