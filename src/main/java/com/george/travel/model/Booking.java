package com.george.travel.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;

@Entity
@Table(name = "booking")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String passengerName;

    @Column(nullable = false, length = 30)
    private String phone;

    @Column(nullable = false, length = 160)
    private String email;

    @Column(nullable = false, length = 200)
    private String pickupLocation;

    @Column(nullable = false, length = 200)
    private String dropoffLocation;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private CabType cabType;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    protected Booking() { }

    public Booking(String passengerName, String phone, String email, String pickupLocation,
                   String dropoffLocation, CabType cabType, Instant createdAt) {
        this.passengerName = passengerName;
        this.phone = phone;
        this.email = email;
        this.pickupLocation = pickupLocation;
        this.dropoffLocation = dropoffLocation;
        this.cabType = cabType;
        this.createdAt = createdAt;
    }

    public long id() { return id == null ? 0 : id; }
    public String passengerName() { return passengerName; }
    public String phone() { return phone; }
    public String email() { return email; }
    public String pickupLocation() { return pickupLocation; }
    public String dropoffLocation() { return dropoffLocation; }
    public CabType cabType() { return cabType; }
    public Instant createdAt() { return createdAt; }

    public Long getId() { return id; }
    public String getPassengerName() { return passengerName; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public String getPickupLocation() { return pickupLocation; }
    public String getDropoffLocation() { return dropoffLocation; }
    public CabType getCabType() { return cabType; }
    public Instant getCreatedAt() { return createdAt; }
}
