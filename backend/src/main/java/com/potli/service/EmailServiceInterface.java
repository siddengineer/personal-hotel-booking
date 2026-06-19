package com.potli.service;

import com.potli.model.Booking;
import com.potli.model.CateringEnquiry;
import com.potli.model.ContactMessage;

/**
 * Interface for email operations — allows easy mocking in tests.
 */
public interface EmailServiceInterface {
    void sendBookingConfirmation(Booking booking);
    void sendCateringEnquiryAck(CateringEnquiry enquiry);
    void notifyRestaurantOfBooking(Booking booking);
    void notifyRestaurantOfCatering(CateringEnquiry enquiry);
    void notifyRestaurantOfContact(ContactMessage msg);
}
