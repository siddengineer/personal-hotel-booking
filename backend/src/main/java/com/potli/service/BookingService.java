package com.potli.service;

import com.potli.dto.BookingRequest;
import com.potli.dto.BookingResponse;
import com.potli.exception.ResourceNotFoundException;
import com.potli.exception.ValidationException;
import com.potli.model.Booking;
import com.potli.repository.BookingRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class BookingService {

    private static final Logger log = LoggerFactory.getLogger(BookingService.class);
    private static final int MAX_GUESTS_PER_SLOT = 200;

    private final BookingRepository bookingRepository;
    private final EmailServiceInterface emailService;

    @Value("${app.buffet.price:379}")
    private int buffetPrice;

    public BookingService(BookingRepository bookingRepository, EmailServiceInterface emailService) {
        this.bookingRepository = bookingRepository;
        this.emailService = emailService;
    }

    public BookingResponse createBooking(BookingRequest request) {
        Long currentGuests = bookingRepository.sumGuestsForSlot(request.getBookingDate(), request.getTimeSlot());
        if (currentGuests == null) currentGuests = 0L;
        if (currentGuests + request.getGuestCount() > MAX_GUESTS_PER_SLOT) {
            throw new ValidationException(
                "This slot is almost full. Only " + (MAX_GUESTS_PER_SLOT - currentGuests) + " seats remaining."
            );
        }

        String ref = generateUniqueRef("PTL");

        Booking booking = new Booking();
        booking.setReferenceNumber(ref);
        booking.setCustomerName(request.getCustomerName());
        booking.setPhone(request.getPhone());
        booking.setEmail(request.getEmail());
        booking.setBookingDate(request.getBookingDate());
        booking.setTimeSlot(request.getTimeSlot());
        booking.setGuestCount(request.getGuestCount());
        booking.setJainPreference(request.getJainPreference());
        booking.setSpecialRequests(request.getSpecialRequests());
        booking.setEstimatedAmount(request.getGuestCount() * buffetPrice);
        booking.setStatus(Booking.BookingStatus.PENDING);

        Booking saved = bookingRepository.save(booking);
        log.info("New booking: {} for {} guests on {}", ref, request.getGuestCount(), request.getBookingDate());

        if (request.getEmail() != null && !request.getEmail().isBlank()) {
            emailService.sendBookingConfirmation(saved);
        }
        emailService.notifyRestaurantOfBooking(saved);

        return BookingResponse.from(saved);
    }

    @Transactional(readOnly = true)
    public BookingResponse getByReference(String ref) {
        Booking b = bookingRepository.findByReferenceNumber(ref)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found: " + ref));
        return BookingResponse.from(b);
    }

    public BookingResponse updateStatus(Long id, Booking.BookingStatus status) {
        Booking b = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found: " + id));
        b.setStatus(status);
        return BookingResponse.from(bookingRepository.save(b));
    }

    public BookingResponse cancelBooking(String ref) {
        Booking b = bookingRepository.findByReferenceNumber(ref)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found: " + ref));
        if (b.getStatus() == Booking.BookingStatus.COMPLETED) {
            throw new ValidationException("Cannot cancel a completed booking.");
        }
        b.setStatus(Booking.BookingStatus.CANCELLED);
        log.info("Booking cancelled: {}", ref);
        return BookingResponse.from(bookingRepository.save(b));
    }

    @Transactional(readOnly = true)
    public Page<BookingResponse> getAllBookings(Pageable pageable) {
        return bookingRepository.findAll(pageable).map(BookingResponse::from);
    }

    @Transactional(readOnly = true)
    public Page<BookingResponse> getBookingsByStatus(Booking.BookingStatus status, Pageable pageable) {
        return bookingRepository.findByStatus(status, pageable).map(BookingResponse::from);
    }

    @Transactional(readOnly = true)
    public List<BookingResponse> getUpcomingBookings() {
        return bookingRepository.findUpcomingBookings(LocalDate.now())
                .stream().map(BookingResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public List<BookingResponse> getBookingsByPhone(String phone) {
        return bookingRepository.findByPhoneOrderByCreatedAtDesc(phone)
                .stream().map(BookingResponse::from).toList();
    }

    private String generateUniqueRef(String prefix) {
        String ref;
        do {
            ref = prefix + "-" + (System.currentTimeMillis() % 1_000_000);
        } while (bookingRepository.existsByReferenceNumber(ref));
        return ref;
    }
}
