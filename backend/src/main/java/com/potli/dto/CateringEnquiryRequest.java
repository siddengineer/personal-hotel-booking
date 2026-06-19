package com.potli.dto;

import com.potli.model.CateringEnquiry;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class CateringEnquiryRequest {

    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 100)
    private String customerName;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^[6-9][0-9]{9}$", message = "Enter a valid 10-digit Indian mobile number")
    private String phone;

    @Email(message = "Enter a valid email address")
    private String email;

    @NotNull(message = "Event date is required")
    @Future(message = "Event date must be in the future")
    private LocalDate eventDate;

    @NotNull(message = "Occasion type is required")
    private CateringEnquiry.OccasionType occasionType;

    @NotNull(message = "Guest range is required")
    private CateringEnquiry.GuestRange guestRange;

    @Size(max = 300)
    private String venueAddress;

    @NotNull(message = "Jain preference is required")
    private CateringEnquiry.JainPreference jainPreference;

    @Size(max = 2000)
    private String requirements;

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String v) { this.customerName = v; }
    public String getPhone() { return phone; }
    public void setPhone(String v) { this.phone = v; }
    public String getEmail() { return email; }
    public void setEmail(String v) { this.email = v; }
    public LocalDate getEventDate() { return eventDate; }
    public void setEventDate(LocalDate v) { this.eventDate = v; }
    public CateringEnquiry.OccasionType getOccasionType() { return occasionType; }
    public void setOccasionType(CateringEnquiry.OccasionType v) { this.occasionType = v; }
    public CateringEnquiry.GuestRange getGuestRange() { return guestRange; }
    public void setGuestRange(CateringEnquiry.GuestRange v) { this.guestRange = v; }
    public String getVenueAddress() { return venueAddress; }
    public void setVenueAddress(String v) { this.venueAddress = v; }
    public CateringEnquiry.JainPreference getJainPreference() { return jainPreference; }
    public void setJainPreference(CateringEnquiry.JainPreference v) { this.jainPreference = v; }
    public String getRequirements() { return requirements; }
    public void setRequirements(String v) { this.requirements = v; }
}
