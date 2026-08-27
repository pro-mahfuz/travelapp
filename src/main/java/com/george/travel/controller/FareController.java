package com.george.travel.controller;

import com.george.travel.model.*;
import com.george.travel.service.FareService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;

@RestController
@RequestMapping("/api/fares")
public class FareController {
    private final FareService fareService;
    public FareController(FareService fareService) { this.fareService = fareService; }

    @PostMapping("/calculate")
    public ResponseEntity<FareResponse> calculate(@Valid @RequestBody FareRequest request) {
        return ResponseEntity.ok(fareService.calculate(request));
    }

    @PostMapping("/calculate-by-reference")
    public ResponseEntity<ReferenceFareResponse> calculateByReference(@Valid @RequestBody ReferenceFareRequest request) {
        return ResponseEntity.ok(fareService.calculateByReference(request));
    }

    @GetMapping("/calculate-by-reference")
    public ResponseEntity<ReferenceFareResponse> calculateByReferenceFromQuery(
            @RequestParam String bookingReference, @RequestParam Double distanceKm, @RequestParam BigDecimal pricePerKm) {
        return ResponseEntity.ok(fareService.calculateByReference(
                new ReferenceFareRequest(bookingReference, distanceKm, pricePerKm)));
    }
}
