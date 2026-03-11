package com.rindra.hotel.controller;

import com.rindra.hotel.entity.Booking;
import com.rindra.hotel.service.BookingService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping("/booking")
    public List<Booking> getBooking() {
        return bookingService.getAllBookings();
    }
}
