package com.george.travel.model;

import java.math.BigDecimal;

public record ReferenceFareResponse(String bookingReference, double distanceKm, BigDecimal pricePerKm,
                                    BigDecimal totalFare) { }
