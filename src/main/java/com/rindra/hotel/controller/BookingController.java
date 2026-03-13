package com.rindra.hotel.controller;

import com.rindra.hotel.entity.Booking;
import com.rindra.hotel.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    @PostMapping("/booking")
    public ResponseEntity<?> createBooking(@Valid @RequestBody Booking booking) {
        try {
            bookingService.addBooking(booking);
            return ResponseEntity.status(HttpStatus.CREATED).body(booking);
        }
        catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
        catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }
}
