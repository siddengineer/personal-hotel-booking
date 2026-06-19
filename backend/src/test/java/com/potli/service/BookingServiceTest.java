package com.potli.service;

import com.potli.dto.BookingRequest;
import com.potli.dto.BookingResponse;
import com.potli.exception.ResourceNotFoundException;
import com.potli.exception.ValidationException;
import com.potli.model.Booking;
import com.potli.repository.BookingRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("BookingService Unit Tests")
class BookingServiceTest {

    @Mock
    private BookingRepository bookingRepository;

    // Always mock the interface — never the concrete class
    @Mock
    private EmailServiceInterface emailService;

    // Manually construct BookingService so we inject the interface mock
    private BookingService bookingService;

    @BeforeEach
    void setUp() {
        bookingService = new BookingService(bookingRepository, emailService);
        ReflectionTestUtils.setField(bookingService, "buffetPrice", 379);
    }

    // ── Create Booking ─────────────────────────────────────────────

    @Test
    @DisplayName("Should create booking and return response with reference number")
    void createBooking_success() {
        BookingRequest req = validRequest();
        when(bookingRepository.sumGuestsForSlot(any(), any())).thenReturn(10L);
        when(bookingRepository.existsByReferenceNumber(any())).thenReturn(false);
        when(bookingRepository.save(any(Booking.class))).thenAnswer(inv -> {
            Booking b = inv.getArgument(0);
            b.setId(1L);
            b.setReferenceNumber("PTL-123456");
            return b;
        });

        BookingResponse response = bookingService.createBooking(req);

        assertThat(response).isNotNull();
        assertThat(response.getReferenceNumber()).isEqualTo("PTL-123456");
        assertThat(response.getCustomerName()).isEqualTo("Rahul Sharma");
        assertThat(response.getGuestCount()).isEqualTo(4);
        assertThat(response.getEstimatedAmount()).isEqualTo(4 * 379);
        assertThat(response.getStatus()).isEqualTo("PENDING");
        verify(bookingRepository).save(any(Booking.class));
    }

    @Test
    @DisplayName("Should calculate estimated amount as guests x buffet price")
    void createBooking_calculatesAmount() {
        BookingRequest req = validRequest();
        req.setGuestCount(6);
        when(bookingRepository.sumGuestsForSlot(any(), any())).thenReturn(0L);
        when(bookingRepository.existsByReferenceNumber(any())).thenReturn(false);
        when(bookingRepository.save(any())).thenAnswer(inv -> {
            Booking b = inv.getArgument(0);
            b.setId(2L);
            b.setReferenceNumber("PTL-999999");
            return b;
        });

        BookingResponse response = bookingService.createBooking(req);
        assertThat(response.getEstimatedAmount()).isEqualTo(6 * 379);
    }

    @Test
    @DisplayName("Should throw ValidationException when slot capacity exceeded")
    void createBooking_slotFull() {
        BookingRequest req = validRequest();
        req.setGuestCount(50);
        when(bookingRepository.sumGuestsForSlot(any(), any())).thenReturn(180L);

        assertThatThrownBy(() -> bookingService.createBooking(req))
                .isInstanceOf(ValidationException.class)
                .hasMessageContaining("slot is almost full");

        verify(bookingRepository, never()).save(any());
    }

    @Test
    @DisplayName("Should notify restaurant on booking creation")
    void createBooking_notifiesRestaurant() {
        when(bookingRepository.sumGuestsForSlot(any(), any())).thenReturn(0L);
        when(bookingRepository.existsByReferenceNumber(any())).thenReturn(false);
        when(bookingRepository.save(any())).thenAnswer(inv -> {
            Booking b = inv.getArgument(0);
            b.setId(3L);
            b.setReferenceNumber("PTL-111");
            return b;
        });

        bookingService.createBooking(validRequest());
        verify(emailService).notifyRestaurantOfBooking(any(Booking.class));
    }

    // ── Get By Reference ───────────────────────────────────────────

    @Test
    @DisplayName("Should return booking when reference exists")
    void getByReference_found() {
        when(bookingRepository.findByReferenceNumber("PTL-123456"))
                .thenReturn(Optional.of(sampleBooking()));

        BookingResponse response = bookingService.getByReference("PTL-123456");

        assertThat(response.getReferenceNumber()).isEqualTo("PTL-123456");
        assertThat(response.getCustomerName()).isEqualTo("Rahul Sharma");
    }

    @Test
    @DisplayName("Should throw ResourceNotFoundException for unknown reference")
    void getByReference_notFound() {
        when(bookingRepository.findByReferenceNumber("PTL-INVALID"))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookingService.getByReference("PTL-INVALID"))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("PTL-INVALID");
    }

    // ── Cancel Booking ─────────────────────────────────────────────

    @Test
    @DisplayName("Should cancel a PENDING booking")
    void cancelBooking_success() {
        Booking booking = sampleBooking();
        booking.setStatus(Booking.BookingStatus.PENDING);
        when(bookingRepository.findByReferenceNumber("PTL-123456"))
                .thenReturn(Optional.of(booking));
        when(bookingRepository.save(any())).thenReturn(booking);

        BookingResponse response = bookingService.cancelBooking("PTL-123456");
        assertThat(response.getStatus()).isEqualTo("CANCELLED");
    }

    @Test
    @DisplayName("Should throw when cancelling a COMPLETED booking")
    void cancelBooking_completed() {
        Booking booking = sampleBooking();
        booking.setStatus(Booking.BookingStatus.COMPLETED);
        when(bookingRepository.findByReferenceNumber("PTL-123456"))
                .thenReturn(Optional.of(booking));

        assertThatThrownBy(() -> bookingService.cancelBooking("PTL-123456"))
                .isInstanceOf(ValidationException.class)
                .hasMessageContaining("Cannot cancel a completed booking");
    }

    // ── Update Status ──────────────────────────────────────────────

    @Test
    @DisplayName("Should update booking status to CONFIRMED")
    void updateStatus_confirmed() {
        Booking booking = sampleBooking();
        when(bookingRepository.findById(1L)).thenReturn(Optional.of(booking));
        when(bookingRepository.save(any())).thenReturn(booking);

        BookingResponse response = bookingService.updateStatus(1L, Booking.BookingStatus.CONFIRMED);
        assertThat(response.getStatus()).isEqualTo("CONFIRMED");
    }

    @Test
    @DisplayName("Should throw when booking ID not found")
    void updateStatus_notFound() {
        when(bookingRepository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookingService.updateStatus(999L, Booking.BookingStatus.CONFIRMED))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    // ── Helpers ────────────────────────────────────────────────────

    private BookingRequest validRequest() {
        BookingRequest req = new BookingRequest();
        req.setCustomerName("Rahul Sharma");
        req.setPhone("9876543210");
        req.setBookingDate(LocalDate.now().plusDays(1));
        req.setTimeSlot(Booking.TimeSlot.LUNCH);
        req.setGuestCount(4);
        req.setJainPreference(Booking.JainPreference.NOT_REQUIRED);
        return req;
    }

    private Booking sampleBooking() {
        Booking b = new Booking();
        b.setId(1L);
        b.setReferenceNumber("PTL-123456");
        b.setCustomerName("Rahul Sharma");
        b.setPhone("9876543210");
        b.setBookingDate(LocalDate.now().plusDays(1));
        b.setTimeSlot(Booking.TimeSlot.LUNCH);
        b.setGuestCount(4);
        b.setJainPreference(Booking.JainPreference.NOT_REQUIRED);
        b.setEstimatedAmount(1516);
        b.setStatus(Booking.BookingStatus.PENDING);
        return b;
    }
}
