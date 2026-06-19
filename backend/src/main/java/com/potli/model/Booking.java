package com.potli.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 20)
    private String referenceNumber;

    @Column(nullable = false, length = 100)
    private String customerName;

    @Column(nullable = false, length = 15)
    private String phone;

    @Column(length = 100)
    private String email;

    @Column(nullable = false)
    private LocalDate bookingDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TimeSlot timeSlot;

    @Column(nullable = false)
    private Integer guestCount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private JainPreference jainPreference;

    @Column(columnDefinition = "TEXT")
    private String specialRequests;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus status = BookingStatus.PENDING;

    @Column(nullable = false)
    private Integer estimatedAmount;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public Booking() {}

    // ── Getters & Setters ────────────────────────────────────────
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getReferenceNumber() { return referenceNumber; }
    public void setReferenceNumber(String referenceNumber) { this.referenceNumber = referenceNumber; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public LocalDate getBookingDate() { return bookingDate; }
    public void setBookingDate(LocalDate bookingDate) { this.bookingDate = bookingDate; }

    public TimeSlot getTimeSlot() { return timeSlot; }
    public void setTimeSlot(TimeSlot timeSlot) { this.timeSlot = timeSlot; }

    public Integer getGuestCount() { return guestCount; }
    public void setGuestCount(Integer guestCount) { this.guestCount = guestCount; }

    public JainPreference getJainPreference() { return jainPreference; }
    public void setJainPreference(JainPreference jainPreference) { this.jainPreference = jainPreference; }

    public String getSpecialRequests() { return specialRequests; }
    public void setSpecialRequests(String specialRequests) { this.specialRequests = specialRequests; }

    public BookingStatus getStatus() { return status; }
    public void setStatus(BookingStatus status) { this.status = status; }

    public Integer getEstimatedAmount() { return estimatedAmount; }
    public void setEstimatedAmount(Integer estimatedAmount) { this.estimatedAmount = estimatedAmount; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    // ── Builder ──────────────────────────────────────────────────
    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final Booking b = new Booking();
        public Builder id(Long v) { b.id = v; return this; }
        public Builder referenceNumber(String v) { b.referenceNumber = v; return this; }
        public Builder customerName(String v) { b.customerName = v; return this; }
        public Builder phone(String v) { b.phone = v; return this; }
        public Builder email(String v) { b.email = v; return this; }
        public Builder bookingDate(LocalDate v) { b.bookingDate = v; return this; }
        public Builder timeSlot(TimeSlot v) { b.timeSlot = v; return this; }
        public Builder guestCount(Integer v) { b.guestCount = v; return this; }
        public Builder jainPreference(JainPreference v) { b.jainPreference = v; return this; }
        public Builder specialRequests(String v) { b.specialRequests = v; return this; }
        public Builder status(BookingStatus v) { b.status = v; return this; }
        public Builder estimatedAmount(Integer v) { b.estimatedAmount = v; return this; }
        public Booking build() { return b; }
    }

    // ── Enums ────────────────────────────────────────────────────
    public enum TimeSlot {
        LUNCH("Lunch (12:00 PM – 3:30 PM)"),
        DINNER("Dinner (7:00 PM – 10:30 PM)");
        private final String display;
        TimeSlot(String display) { this.display = display; }
        public String getDisplay() { return display; }
    }

    public enum JainPreference { NOT_REQUIRED, ALL_GUESTS, SOME_GUESTS }

    public enum BookingStatus { PENDING, CONFIRMED, CANCELLED, COMPLETED, NO_SHOW }
}
