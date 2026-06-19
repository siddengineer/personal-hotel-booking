package com.potli.controller;

import com.potli.dto.ApiResponse;
import com.potli.dto.BookingResponse;
import com.potli.model.Booking;
import com.potli.model.CateringEnquiry;
import com.potli.repository.BookingRepository;
import com.potli.repository.CateringEnquiryRepository;
import com.potli.repository.ContactMessageRepository;
import com.potli.service.BookingService;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasAnyRole('ADMIN','STAFF')")
public class AdminDashboardController {

    private final BookingRepository bookingRepo;
    private final CateringEnquiryRepository cateringRepo;
    private final ContactMessageRepository contactRepo;
    private final BookingService bookingService;

    public AdminDashboardController(BookingRepository bookingRepo,
                                    CateringEnquiryRepository cateringRepo,
                                    ContactMessageRepository contactRepo,
                                    BookingService bookingService) {
        this.bookingRepo  = bookingRepo;
        this.cateringRepo = cateringRepo;
        this.contactRepo  = contactRepo;
        this.bookingService = bookingService;
    }

    @GetMapping("/dashboard")
    public ResponseEntity<ApiResponse<DashboardStats>> getDashboard() {
        LocalDate today = LocalDate.now();
        long todayLunch   = bookingRepo.countActiveBookingsForSlot(today, Booking.TimeSlot.LUNCH);
        long todayDinner  = bookingRepo.countActiveBookingsForSlot(today, Booking.TimeSlot.DINNER);
        Long lunchGuests  = bookingRepo.sumGuestsForSlot(today, Booking.TimeSlot.LUNCH);
        Long dinnerGuests = bookingRepo.sumGuestsForSlot(today, Booking.TimeSlot.DINNER);

        DashboardStats stats = new DashboardStats(
            bookingRepo.count(),
            cateringRepo.count(),
            contactRepo.countByIsRead(false),
            todayLunch,
            todayDinner,
            lunchGuests  != null ? lunchGuests  : 0,
            dinnerGuests != null ? dinnerGuests : 0,
            bookingRepo.findByStatus(Booking.BookingStatus.PENDING, Pageable.unpaged()).getTotalElements(),
            cateringRepo.findByStatus(CateringEnquiry.EnquiryStatus.NEW, Pageable.unpaged()).getTotalElements()
        );
        return ResponseEntity.ok(ApiResponse.success("Dashboard stats", stats));
    }

    @GetMapping("/today")
    public ResponseEntity<ApiResponse<List<BookingResponse>>> getTodayBookings() {
        List<BookingResponse> today = bookingService.getUpcomingBookings().stream()
                .filter(b -> b.getBookingDate().equals(LocalDate.now()))
                .toList();
        return ResponseEntity.ok(ApiResponse.success("Today's bookings", today));
    }

    public static class DashboardStats {
        public final long totalBookings;
        public final long totalCateringEnquiries;
        public final long unreadMessages;
        public final long todayLunchBookings;
        public final long todayDinnerBookings;
        public final long todayLunchGuests;
        public final long todayDinnerGuests;
        public final long pendingBookings;
        public final long newCateringEnquiries;

        public DashboardStats(long totalBookings, long totalCateringEnquiries, long unreadMessages,
                              long todayLunchBookings, long todayDinnerBookings,
                              long todayLunchGuests, long todayDinnerGuests,
                              long pendingBookings, long newCateringEnquiries) {
            this.totalBookings          = totalBookings;
            this.totalCateringEnquiries = totalCateringEnquiries;
            this.unreadMessages         = unreadMessages;
            this.todayLunchBookings     = todayLunchBookings;
            this.todayDinnerBookings    = todayDinnerBookings;
            this.todayLunchGuests       = todayLunchGuests;
            this.todayDinnerGuests      = todayDinnerGuests;
            this.pendingBookings        = pendingBookings;
            this.newCateringEnquiries   = newCateringEnquiries;
        }
    }
}
