package com.george.travel.service;

import com.george.travel.model.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.assertEquals;

class FareServiceTest {
    private final FareService service = new FareService();
    @Test void calculatesSedanFare() {
        FareResponse fare = service.calculate(new FareRequest(10.0, CabType.SEDAN));
        assertEquals(new BigDecimal("28.50"), fare.totalFare());
    }
    @Test void appliesSuvRates() {
        FareResponse fare = service.calculate(new FareRequest(4.0, CabType.SUV));
        assertEquals(new BigDecimal("24.50"), fare.totalFare());
    }
    @Test void calculatesFareFromBookingReferenceDistanceAndPrice() {
        ReferenceFareResponse fare = service.calculateByReference(
                new ReferenceFareRequest("BK-1001", 12.5, new BigDecimal("1.80")));
        assertEquals("BK-1001", fare.bookingReference());
        assertEquals(new BigDecimal("22.50"), fare.totalFare());
    }
}
