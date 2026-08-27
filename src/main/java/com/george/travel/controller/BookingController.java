package com.george.travel.controller;

import com.george.travel.model.*;
import com.george.travel.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    private final BookingService bookingService;
    public BookingController(BookingService bookingService) { this.bookingService = bookingService; }

    @PostMapping
    public ResponseEntity<Booking> create(@Valid @RequestBody BookingRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(bookingService.create(request));
    }
    @GetMapping public List<Booking> all() { return bookingService.findAll(); }
    @GetMapping("/{id}") public Booking byId(@PathVariable long id) {
        return bookingService.findById(id).orElseThrow(() -> new BookingNotFoundException(id));
    }
    @ResponseStatus(HttpStatus.NOT_FOUND)
    static class BookingNotFoundException extends RuntimeException { BookingNotFoundException(long id) { super("Booking " + id + " was not found"); } }
}
