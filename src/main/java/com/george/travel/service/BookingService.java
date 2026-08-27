package com.george.travel.service;

import com.george.travel.model.*;
import com.george.travel.repository.BookingRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.*;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    public Booking create(BookingRequest request) {
        Booking booking = new Booking(request.passengerName(), request.phone(), request.email(),
                request.pickupLocation(), request.dropoffLocation(), request.cabType(), Instant.now());
        return bookingRepository.save(booking);
    }

    public List<Booking> findAll() { return bookingRepository.findAll(Sort.by(Sort.Direction.ASC, "id")); }
    public Optional<Booking> findById(long id) { return bookingRepository.findById(id); }
}
