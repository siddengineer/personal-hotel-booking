package com.potli.dto;

import com.potli.model.Booking;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class BookingResponse {

    private Long id;
    private String referenceNumber;
    private String customerName;
    private String phone;
    private String email;
    private LocalDate bookingDate;
    private String timeSlot;
    private Integer guestCount;
    private String jainPreference;
    private String specialRequests;
    private String status;
    private Integer estimatedAmount;
    private LocalDateTime createdAt;

    public BookingResponse() {}

    public static BookingResponse from(Booking b) {
        BookingResponse r = new BookingResponse();
        r.id              = b.getId();
        r.referenceNumber = b.getReferenceNumber();
        r.customerName    = b.getCustomerName();
        r.phone           = b.getPhone();
        r.email           = b.getEmail();
        r.bookingDate     = b.getBookingDate();
        r.timeSlot        = b.getTimeSlot().getDisplay();
        r.guestCount      = b.getGuestCount();
        r.jainPreference  = b.getJainPreference().name();
        r.specialRequests = b.getSpecialRequests();
        r.status          = b.getStatus().name();
        r.estimatedAmount = b.getEstimatedAmount();
        r.createdAt       = b.getCreatedAt();
        return r;
    }

    public Long getId()                  { return id; }
    public String getReferenceNumber()   { return referenceNumber; }
    public String getCustomerName()      { return customerName; }
    public String getPhone()             { return phone; }
    public String getEmail()             { return email; }
    public LocalDate getBookingDate()    { return bookingDate; }
    public String getTimeSlot()          { return timeSlot; }
    public Integer getGuestCount()       { return guestCount; }
    public String getJainPreference()    { return jainPreference; }
    public String getSpecialRequests()   { return specialRequests; }
    public String getStatus()            { return status; }
    public Integer getEstimatedAmount()  { return estimatedAmount; }
    public LocalDateTime getCreatedAt()  { return createdAt; }
}
