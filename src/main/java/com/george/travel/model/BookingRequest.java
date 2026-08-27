package com.george.travel.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record BookingRequest(
        @NotBlank String passengerName, @NotBlank String phone, @NotBlank @Email String email,
        @NotBlank String pickupLocation, @NotBlank String dropoffLocation, @NotNull CabType cabType) { }
