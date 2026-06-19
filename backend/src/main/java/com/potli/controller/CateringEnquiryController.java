package com.potli.controller;

import com.potli.dto.*;
import com.potli.model.CateringEnquiry;
import com.potli.service.CateringEnquiryService;
import jakarta.validation.Valid;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/catering-enquiries")
public class CateringEnquiryController {

    private final CateringEnquiryService service;

    public CateringEnquiryController(CateringEnquiryService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CateringEnquiryResponse>> create(@Valid @RequestBody CateringEnquiryRequest request) {
        CateringEnquiryResponse response = service.createEnquiry(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Enquiry received! Reference: " + response.getReferenceNumber(), response));
    }

    @GetMapping("/reference/{ref}")
    public ResponseEntity<ApiResponse<CateringEnquiryResponse>> getByRef(@PathVariable String ref) {
        return ResponseEntity.ok(ApiResponse.success("Enquiry found", service.getByReference(ref)));
    }

    @GetMapping("/phone/{phone}")
    public ResponseEntity<ApiResponse<List<CateringEnquiryResponse>>> getByPhone(@PathVariable String phone) {
        return ResponseEntity.ok(ApiResponse.success("Enquiries found", service.getByPhone(phone)));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','STAFF')")
    public ResponseEntity<ApiResponse<Page<CateringEnquiryResponse>>> getAll(
            @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "20") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return ResponseEntity.ok(ApiResponse.success("Enquiries", service.getAllEnquiries(pageable)));
    }

    @GetMapping("/status/{status}")
    @PreAuthorize("hasAnyRole('ADMIN','STAFF')")
    public ResponseEntity<ApiResponse<Page<CateringEnquiryResponse>>> getByStatus(
            @PathVariable CateringEnquiry.EnquiryStatus status,
            @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "20") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("eventDate").ascending());
        return ResponseEntity.ok(ApiResponse.success("Enquiries by status", service.getByStatus(status, pageable)));
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('ADMIN','STAFF')")
    public ResponseEntity<ApiResponse<CateringEnquiryResponse>> updateStatus(
            @PathVariable Long id, @RequestBody Map<String, Object> body) {
        CateringEnquiry.EnquiryStatus status = CateringEnquiry.EnquiryStatus.valueOf((String) body.get("status"));
        Integer price = body.containsKey("quotedPricePerPlate") ? (Integer) body.get("quotedPricePerPlate") : null;
        return ResponseEntity.ok(ApiResponse.success("Updated", service.updateStatus(id, status, price)));
    }

    @PatchMapping("/{id}/notes")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<CateringEnquiryResponse>> addNote(
            @PathVariable Long id, @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(ApiResponse.success("Note saved", service.addInternalNote(id, body.get("note"))));
    }
}
