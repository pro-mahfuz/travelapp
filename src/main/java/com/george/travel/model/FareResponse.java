package com.george.travel.model;

import java.math.BigDecimal;

public record FareResponse(CabType cabType, double distanceKm, BigDecimal baseFare, BigDecimal perKmRate,
                           BigDecimal bookingFee, BigDecimal totalFare) { }
