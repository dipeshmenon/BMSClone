package com.example.booking.controller;

import com.example.booking.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping("/book/{seatId}")
    public ResponseEntity<String> bookSeat(@PathVariable Long seatId) {
        String result = bookingService.bookSeat(seatId);
        return ResponseEntity.ok(result);
    }
}
