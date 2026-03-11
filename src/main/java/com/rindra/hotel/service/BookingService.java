package com.rindra.hotel.service;

import com.rindra.hotel.entity.Booking;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class BookingService {
    private final List<Booking> bookings = new ArrayList<>();

    public List<Booking> getAllBookings() {
        return bookings;
    }

    public void addBooking(Booking booking) {
        boolean isTaken = false;

        for (Booking r : bookings) {
            if ((r.room() == booking.room())
                    && r.bookingDate().equals(booking.bookingDate())) {
                isTaken = true;
                break;
            }
        }
        if (isTaken) {
            throw new IllegalStateException("Cannot add booking with taken room or reservation date");
        }
        bookings.add(booking);
    }
}
