package com.example.meeting_room_booking;


import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }
    @PostMapping
    public ResponseEntity<Booking> bookMeetingRoom(
            @RequestBody BookingRequest request) {

        Booking booking = bookingService.bookMeetingRoom(
                request.getDate(),
                request.getStartTime(),
                request.getEndTime()
        );

        return ResponseEntity.ok(booking);
    }

    @GetMapping
    public ResponseEntity<List<Booking>> getAllBookings() {

        List<Booking> bookings =
                bookingService.getAllBookings();

        return ResponseEntity.ok(bookings);
    }

    @DeleteMapping("/{bookingId}")
    public ResponseEntity<String> cancelBooking(
            @PathVariable int bookingId) {

        boolean cancelled =
                bookingService.cancelBooking(bookingId);

        if (cancelled) {
            return ResponseEntity.ok(
                    "Booking cancelled successfully!"
            );
        }

        return ResponseEntity.status(404).body(
                "Booking ID not found."
        );
    }
}
