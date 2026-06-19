package com.potli.controller;

import com.potli.dto.ApiResponse;
import com.potli.dto.BookingRequest;
import com.potli.dto.BookingResponse;
import com.potli.model.Booking;
import com.potli.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<BookingResponse>> createBooking(@Valid @RequestBody BookingRequest request) {
        BookingResponse response = bookingService.createBooking(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Booking confirmed! Reference: " + response.getReferenceNumber(), response));
    }

    @GetMapping("/reference/{ref}")
    public ResponseEntity<ApiResponse<BookingResponse>> getByReference(@PathVariable String ref) {
        return ResponseEntity.ok(ApiResponse.success("Booking found", bookingService.getByReference(ref)));
    }

    @PostMapping("/{ref}/cancel")
    public ResponseEntity<ApiResponse<BookingResponse>> cancelBooking(@PathVariable String ref) {
        return ResponseEntity.ok(ApiResponse.success("Booking cancelled", bookingService.cancelBooking(ref)));
    }

    @GetMapping("/phone/{phone}")
    public ResponseEntity<ApiResponse<List<BookingResponse>>> getByPhone(@PathVariable String phone) {
        return ResponseEntity.ok(ApiResponse.success("Bookings found", bookingService.getBookingsByPhone(phone)));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','STAFF')")
    public ResponseEntity<ApiResponse<Page<BookingResponse>>> getAllBookings(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String direction) {
        Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return ResponseEntity.ok(ApiResponse.success("Bookings retrieved", bookingService.getAllBookings(pageable)));
    }

    @GetMapping("/status/{status}")
    @PreAuthorize("hasAnyRole('ADMIN','STAFF')")
    public ResponseEntity<ApiResponse<Page<BookingResponse>>> getByStatus(
            @PathVariable Booking.BookingStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("bookingDate").descending());
        return ResponseEntity.ok(ApiResponse.success("Bookings by status", bookingService.getBookingsByStatus(status, pageable)));
    }

    @GetMapping("/upcoming")
    @PreAuthorize("hasAnyRole('ADMIN','STAFF')")
    public ResponseEntity<ApiResponse<List<BookingResponse>>> getUpcoming() {
        return ResponseEntity.ok(ApiResponse.success("Upcoming bookings", bookingService.getUpcomingBookings()));
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('ADMIN','STAFF')")
    public ResponseEntity<ApiResponse<BookingResponse>> updateStatus(
            @PathVariable Long id, @RequestParam Booking.BookingStatus status) {
        return ResponseEntity.ok(ApiResponse.success("Status updated", bookingService.updateStatus(id, status)));
    }
}
