package com.george.travel.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record ReferenceFareRequest(@NotBlank String bookingReference, @NotNull @Positive Double distanceKm,
                                  @NotNull @Positive BigDecimal pricePerKm) { }
