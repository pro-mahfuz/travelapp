package com.george.travel.service;

import com.george.travel.model.*;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class FareService {
    private static final BigDecimal BOOKING_FEE = new BigDecimal("2.50");

    public FareResponse calculate(FareRequest request) {
        BigDecimal base = switch (request.cabType()) {
            case MINI -> new BigDecimal("5.00");
            case SEDAN -> new BigDecimal("8.00");
            case SUV -> new BigDecimal("12.00");
        };
        BigDecimal rate = switch (request.cabType()) {
            case MINI -> new BigDecimal("1.20");
            case SEDAN -> new BigDecimal("1.80");
            case SUV -> new BigDecimal("2.50");
        };
        BigDecimal total = base.add(rate.multiply(BigDecimal.valueOf(request.distanceKm())))
                .add(BOOKING_FEE).setScale(2, RoundingMode.HALF_UP);
        return new FareResponse(request.cabType(), request.distanceKm(), base, rate, BOOKING_FEE, total);
    }

    public ReferenceFareResponse calculateByReference(ReferenceFareRequest request) {
        BigDecimal total = request.pricePerKm().multiply(BigDecimal.valueOf(request.distanceKm()))
                .setScale(2, RoundingMode.HALF_UP);
        return new ReferenceFareResponse(request.bookingReference(), request.distanceKm(), request.pricePerKm(), total);
    }
}
