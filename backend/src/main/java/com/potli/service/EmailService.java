package com.potli.service;

import com.potli.model.Booking;
import com.potli.model.CateringEnquiry;
import com.potli.model.ContactMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailService implements EmailServiceInterface {

    private static final Logger log = LoggerFactory.getLogger(EmailService.class);

    private final JavaMailSender mailSender;

    @Value("${app.mail.from:noreply@potli.in}")
    private String fromEmail;

    @Value("${app.mail.restaurant:restaurant@potli.in}")
    private String restaurantEmail;

    @Value("${app.restaurant.name:Potli Full of Foods}")
    private String restaurantName;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Async
    public void sendBookingConfirmation(Booking booking) {
        if (booking.getEmail() == null || booking.getEmail().isBlank()) return;
        try {
            String subject = "Booking Confirmed – " + booking.getReferenceNumber() + " | Potli";
            String body = buildBookingHtml(booking);
            sendHtml(booking.getEmail(), subject, body);
            log.info("Booking confirmation sent to {}", booking.getEmail());
        } catch (Exception e) {
            log.error("Failed to send booking confirmation: {}", e.getMessage());
        }
    }

    @Async
    public void sendCateringEnquiryAck(CateringEnquiry enquiry) {
        if (enquiry.getEmail() == null || enquiry.getEmail().isBlank()) return;
        try {
            String subject = "Enquiry Received – " + enquiry.getReferenceNumber() + " | Potli Catering";
            String body = buildCateringHtml(enquiry);
            sendHtml(enquiry.getEmail(), subject, body);
            log.info("Catering ack sent to {}", enquiry.getEmail());
        } catch (Exception e) {
            log.error("Failed to send catering ack: {}", e.getMessage());
        }
    }

    @Async
    public void notifyRestaurantOfBooking(Booking b) {
        try {
            String subject = "NEW BOOKING: " + b.getReferenceNumber() + " – " + b.getCustomerName();
            String body = "<pre>"
                + "Reference : " + b.getReferenceNumber() + "\n"
                + "Customer  : " + b.getCustomerName() + "\n"
                + "Phone     : " + b.getPhone() + "\n"
                + "Date      : " + b.getBookingDate() + "\n"
                + "Slot      : " + b.getTimeSlot().getDisplay() + "\n"
                + "Guests    : " + b.getGuestCount() + "\n"
                + "Jain      : " + b.getJainPreference() + "\n"
                + "Amount    : Rs." + b.getEstimatedAmount() + "\n"
                + "Notes     : " + (b.getSpecialRequests() != null ? b.getSpecialRequests() : "None") + "\n"
                + "</pre>";
            sendHtml(restaurantEmail, subject, body);
        } catch (Exception e) {
            log.error("Failed to notify restaurant of booking: {}", e.getMessage());
        }
    }

    @Async
    public void notifyRestaurantOfCatering(CateringEnquiry e) {
        try {
            String subject = "NEW CATERING: " + e.getReferenceNumber() + " – " + e.getOccasionType().getDisplay();
            String body = "<pre>"
                + "Reference : " + e.getReferenceNumber() + "\n"
                + "Customer  : " + e.getCustomerName() + "\n"
                + "Phone     : " + e.getPhone() + "\n"
                + "Event     : " + e.getOccasionType().getDisplay() + "\n"
                + "Date      : " + e.getEventDate() + "\n"
                + "Guests    : " + e.getGuestRange().getDisplay() + "\n"
                + "Venue     : " + (e.getVenueAddress() != null ? e.getVenueAddress() : "Not specified") + "\n"
                + "Jain      : " + e.getJainPreference() + "\n"
                + "Notes     : " + (e.getRequirements() != null ? e.getRequirements() : "None") + "\n"
                + "</pre>";
            sendHtml(restaurantEmail, subject, body);
        } catch (Exception ex) {
            log.error("Failed to notify restaurant of catering: {}", ex.getMessage());
        }
    }

    @Async
    public void notifyRestaurantOfContact(ContactMessage msg) {
        try {
            String subject = "Contact Message: " + msg.getSubject() + " – " + msg.getName();
            String body = "<pre>"
                + "From    : " + msg.getName() + "\n"
                + "Phone   : " + msg.getPhone() + "\n"
                + "Email   : " + (msg.getEmail() != null ? msg.getEmail() : "Not provided") + "\n"
                + "Subject : " + msg.getSubject() + "\n\n"
                + "Message :\n" + msg.getMessage() + "\n"
                + "</pre>";
            sendHtml(restaurantEmail, subject, body);
        } catch (Exception e) {
            log.error("Failed to notify restaurant of contact: {}", e.getMessage());
        }
    }

    private String buildBookingHtml(Booking b) {
        return "<html><body style='font-family:Arial,sans-serif;'>"
            + "<h2 style='color:#D4A017;'>Potli – Booking Confirmed!</h2>"
            + "<p>Hi " + b.getCustomerName() + ", your table is reserved.</p>"
            + "<table><tr><td><b>Reference</b></td><td>" + b.getReferenceNumber() + "</td></tr>"
            + "<tr><td><b>Date</b></td><td>" + b.getBookingDate() + "</td></tr>"
            + "<tr><td><b>Slot</b></td><td>" + b.getTimeSlot().getDisplay() + "</td></tr>"
            + "<tr><td><b>Guests</b></td><td>" + b.getGuestCount() + "</td></tr>"
            + "<tr><td><b>Jain Food</b></td><td>" + b.getJainPreference() + "</td></tr>"
            + "<tr><td><b>Est. Amount</b></td><td>Rs." + b.getEstimatedAmount() + "* (+GST)</td></tr>"
            + "</table>"
            + "<p><b>Address:</b> Majestique Memories, Mohammadwadi, Pune 411060</p>"
            + "<p><b>Phone:</b> 91580 32002</p>"
            + "</body></html>";
    }

    private String buildCateringHtml(CateringEnquiry e) {
        return "<html><body style='font-family:Arial,sans-serif;'>"
            + "<h2 style='color:#D4A017;'>Potli – Catering Enquiry Received!</h2>"
            + "<p>Hi " + e.getCustomerName() + ", we received your enquiry.</p>"
            + "<table><tr><td><b>Reference</b></td><td>" + e.getReferenceNumber() + "</td></tr>"
            + "<tr><td><b>Occasion</b></td><td>" + e.getOccasionType().getDisplay() + "</td></tr>"
            + "<tr><td><b>Event Date</b></td><td>" + e.getEventDate() + "</td></tr>"
            + "<tr><td><b>Guests</b></td><td>" + e.getGuestRange().getDisplay() + "</td></tr>"
            + "</table>"
            + "<p>Our team will call you at <b>" + e.getPhone() + "</b> within 2 hours.</p>"
            + "<p><b>Catering:</b> 91588 22002 | 99219 98586</p>"
            + "</body></html>";
    }

    private void sendHtml(String to, String subject, String html) throws Exception {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
        helper.setFrom(fromEmail, restaurantName);
        helper.setTo(to);
        helper.setSubject(subject);
        helper.setText(html, true);
        mailSender.send(message);
    }
}
