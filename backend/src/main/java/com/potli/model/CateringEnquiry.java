package com.potli.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "catering_enquiries")
public class CateringEnquiry {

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
    private LocalDate eventDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OccasionType occasionType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private GuestRange guestRange;

    @Column(length = 300)
    private String venueAddress;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private JainPreference jainPreference;

    @Column(columnDefinition = "TEXT")
    private String requirements;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EnquiryStatus status = EnquiryStatus.NEW;

    @Column(columnDefinition = "TEXT")
    private String internalNotes;

    @Column
    private Integer quotedPricePerPlate;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public CateringEnquiry() {}

    // ── Getters & Setters ─────────────────────────────────────────
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getReferenceNumber() { return referenceNumber; }
    public void setReferenceNumber(String v) { this.referenceNumber = v; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String v) { this.customerName = v; }

    public String getPhone() { return phone; }
    public void setPhone(String v) { this.phone = v; }

    public String getEmail() { return email; }
    public void setEmail(String v) { this.email = v; }

    public LocalDate getEventDate() { return eventDate; }
    public void setEventDate(LocalDate v) { this.eventDate = v; }

    public OccasionType getOccasionType() { return occasionType; }
    public void setOccasionType(OccasionType v) { this.occasionType = v; }

    public GuestRange getGuestRange() { return guestRange; }
    public void setGuestRange(GuestRange v) { this.guestRange = v; }

    public String getVenueAddress() { return venueAddress; }
    public void setVenueAddress(String v) { this.venueAddress = v; }

    public JainPreference getJainPreference() { return jainPreference; }
    public void setJainPreference(JainPreference v) { this.jainPreference = v; }

    public String getRequirements() { return requirements; }
    public void setRequirements(String v) { this.requirements = v; }

    public EnquiryStatus getStatus() { return status; }
    public void setStatus(EnquiryStatus v) { this.status = v; }

    public String getInternalNotes() { return internalNotes; }
    public void setInternalNotes(String v) { this.internalNotes = v; }

    public Integer getQuotedPricePerPlate() { return quotedPricePerPlate; }
    public void setQuotedPricePerPlate(Integer v) { this.quotedPricePerPlate = v; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime v) { this.createdAt = v; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime v) { this.updatedAt = v; }

    // ── Builder ───────────────────────────────────────────────────
    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final CateringEnquiry e = new CateringEnquiry();
        public Builder referenceNumber(String v)   { e.referenceNumber = v; return this; }
        public Builder customerName(String v)      { e.customerName = v; return this; }
        public Builder phone(String v)             { e.phone = v; return this; }
        public Builder email(String v)             { e.email = v; return this; }
        public Builder eventDate(LocalDate v)      { e.eventDate = v; return this; }
        public Builder occasionType(OccasionType v){ e.occasionType = v; return this; }
        public Builder guestRange(GuestRange v)    { e.guestRange = v; return this; }
        public Builder venueAddress(String v)      { e.venueAddress = v; return this; }
        public Builder jainPreference(JainPreference v) { e.jainPreference = v; return this; }
        public Builder requirements(String v)      { e.requirements = v; return this; }
        public Builder status(EnquiryStatus v)     { e.status = v; return this; }
        public CateringEnquiry build()             { return e; }
    }

    // ── Enums ─────────────────────────────────────────────────────
    public enum OccasionType {
        MARRIAGE_FUNCTION("Marriage Function"),
        RECEPTION_FUNCTION("Reception Function"),
        BIRTHDAY_PARTY("Birthday Party"),
        MARRIAGE_ANNIVERSARY("Marriage Anniversary"),
        KITTY_PARTY("Kitty Party"),
        OPENING_CEREMONY("Opening Ceremony"),
        CORPORATE_EVENT("Corporate Event"),
        OTHER("Other");
        private final String display;
        OccasionType(String display) { this.display = display; }
        public String getDisplay() { return display; }
    }

    public enum GuestRange {
        UNDER_50("Under 50"), RANGE_50_100("50 – 100"),
        RANGE_100_200("100 – 200"), RANGE_200_500("200 – 500"), ABOVE_500("500+");
        private final String display;
        GuestRange(String display) { this.display = display; }
        public String getDisplay() { return display; }
    }

    public enum JainPreference { NOT_REQUIRED, YES, PARTIALLY }

    public enum EnquiryStatus { NEW, CONTACTED, QUOTED, CONFIRMED, COMPLETED, CANCELLED }
}
