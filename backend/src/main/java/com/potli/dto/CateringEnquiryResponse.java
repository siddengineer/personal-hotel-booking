package com.potli.dto;

import com.potli.model.CateringEnquiry;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class CateringEnquiryResponse {

    private Long id;
    private String referenceNumber;
    private String customerName;
    private String phone;
    private String email;
    private LocalDate eventDate;
    private String occasionType;
    private String guestRange;
    private String venueAddress;
    private String jainPreference;
    private String requirements;
    private String status;
    private Integer quotedPricePerPlate;
    private LocalDateTime createdAt;

    public CateringEnquiryResponse() {}

    public static CateringEnquiryResponse from(CateringEnquiry e) {
        CateringEnquiryResponse r = new CateringEnquiryResponse();
        r.id                  = e.getId();
        r.referenceNumber     = e.getReferenceNumber();
        r.customerName        = e.getCustomerName();
        r.phone               = e.getPhone();
        r.email               = e.getEmail();
        r.eventDate           = e.getEventDate();
        r.occasionType        = e.getOccasionType().getDisplay();
        r.guestRange          = e.getGuestRange().getDisplay();
        r.venueAddress        = e.getVenueAddress();
        r.jainPreference      = e.getJainPreference().name();
        r.requirements        = e.getRequirements();
        r.status              = e.getStatus().name();
        r.quotedPricePerPlate = e.getQuotedPricePerPlate();
        r.createdAt           = e.getCreatedAt();
        return r;
    }

    public Long getId()                   { return id; }
    public String getReferenceNumber()    { return referenceNumber; }
    public String getCustomerName()       { return customerName; }
    public String getPhone()              { return phone; }
    public String getEmail()              { return email; }
    public LocalDate getEventDate()       { return eventDate; }
    public String getOccasionType()       { return occasionType; }
    public String getGuestRange()         { return guestRange; }
    public String getVenueAddress()       { return venueAddress; }
    public String getJainPreference()     { return jainPreference; }
    public String getRequirements()       { return requirements; }
    public String getStatus()             { return status; }
    public Integer getQuotedPricePerPlate(){ return quotedPricePerPlate; }
    public LocalDateTime getCreatedAt()   { return createdAt; }
}
