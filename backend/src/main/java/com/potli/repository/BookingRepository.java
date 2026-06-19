package com.potli.repository;

import com.potli.model.Booking;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    Optional<Booking> findByReferenceNumber(String referenceNumber);

    boolean existsByReferenceNumber(String referenceNumber);

    List<Booking> findByBookingDateAndTimeSlot(LocalDate date, Booking.TimeSlot slot);

    Page<Booking> findByStatus(Booking.BookingStatus status, Pageable pageable);

    Page<Booking> findByBookingDateBetween(LocalDate from, LocalDate to, Pageable pageable);

    @Query("SELECT COUNT(b) FROM Booking b WHERE b.bookingDate = :date AND b.timeSlot = :slot AND b.status <> 'CANCELLED'")
    long countActiveBookingsForSlot(LocalDate date, Booking.TimeSlot slot);

    @Query("SELECT SUM(b.guestCount) FROM Booking b WHERE b.bookingDate = :date AND b.timeSlot = :slot AND b.status <> 'CANCELLED'")
    Long sumGuestsForSlot(LocalDate date, Booking.TimeSlot slot);

    List<Booking> findByPhoneOrderByCreatedAtDesc(String phone);

    @Query("SELECT b FROM Booking b WHERE b.bookingDate >= :today ORDER BY b.bookingDate ASC, b.timeSlot ASC")
    List<Booking> findUpcomingBookings(LocalDate today);
}
