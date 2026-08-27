package com.george.travel.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record FareRequest(@NotNull @Positive Double distanceKm, @NotNull CabType cabType) { }
