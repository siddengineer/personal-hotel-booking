package com.potli.dto;

import com.potli.model.Booking;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class BookingRequest {

    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    private String customerName;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^[6-9][0-9]{9}$", message = "Enter a valid 10-digit Indian mobile number")
    private String phone;

    @Email(message = "Enter a valid email address")
    private String email;

    @NotNull(message = "Booking date is required")
    @Future(message = "Booking date must be in the future")
    private LocalDate bookingDate;

    @NotNull(message = "Time slot is required")
    private Booking.TimeSlot timeSlot;

    @NotNull(message = "Guest count is required")
    @Min(value = 1, message = "At least 1 guest required")
    @Max(value = 500, message = "For groups over 500, please use catering enquiry")
    private Integer guestCount;

    @NotNull(message = "Jain preference is required")
    private Booking.JainPreference jainPreference;

    @Size(max = 1000, message = "Special requests cannot exceed 1000 characters")
    private String specialRequests;

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String v) { this.customerName = v; }
    public String getPhone() { return phone; }
    public void setPhone(String v) { this.phone = v; }
    public String getEmail() { return email; }
    public void setEmail(String v) { this.email = v; }
    public LocalDate getBookingDate() { return bookingDate; }
    public void setBookingDate(LocalDate v) { this.bookingDate = v; }
    public Booking.TimeSlot getTimeSlot() { return timeSlot; }
    public void setTimeSlot(Booking.TimeSlot v) { this.timeSlot = v; }
    public Integer getGuestCount() { return guestCount; }
    public void setGuestCount(Integer v) { this.guestCount = v; }
    public Booking.JainPreference getJainPreference() { return jainPreference; }
    public void setJainPreference(Booking.JainPreference v) { this.jainPreference = v; }
    public String getSpecialRequests() { return specialRequests; }
    public void setSpecialRequests(String v) { this.specialRequests = v; }
}
