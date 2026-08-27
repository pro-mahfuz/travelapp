package com.george.travel.service;

import com.george.travel.model.*;
import com.george.travel.repository.BookingRepository;
import org.junit.jupiter.api.Test;
import org.springframework.data.domain.Sort;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class BookingServiceTest {
    @Test void createsAndFindsBooking() throws Exception {
        BookingRepository repository = mock(BookingRepository.class);
        when(repository.save(any(Booking.class))).thenAnswer(invocation -> {
            Booking booking = invocation.getArgument(0);
            Field id = Booking.class.getDeclaredField("id");
            id.setAccessible(true);
            id.set(booking, 1L);
            return booking;
        });

        BookingService service = new BookingService(repository);
        Booking created = service.create(new BookingRequest("Alex Morgan", "+971500000000", "alex@example.com", "Marina", "Airport", CabType.SEDAN));
        when(repository.findAll(any(Sort.class))).thenReturn(List.of(created));
        when(repository.findById(created.id())).thenReturn(Optional.of(created));

        assertEquals(1, created.id());
        assertEquals(1, service.findAll().size());
        assertTrue(service.findById(created.id()).isPresent());
        verify(repository).save(any(Booking.class));
    }
}
