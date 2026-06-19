package com.potli.service;

import com.potli.dto.CateringEnquiryRequest;
import com.potli.dto.CateringEnquiryResponse;
import com.potli.exception.ResourceNotFoundException;
import com.potli.model.CateringEnquiry;
import com.potli.repository.CateringEnquiryRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class CateringEnquiryService {

    private static final Logger log = LoggerFactory.getLogger(CateringEnquiryService.class);

    private final CateringEnquiryRepository repository;
    private final EmailServiceInterface emailService;

    public CateringEnquiryService(CateringEnquiryRepository repository, EmailServiceInterface emailService) {
        this.repository = repository;
        this.emailService = emailService;
    }

    public CateringEnquiryResponse createEnquiry(CateringEnquiryRequest request) {
        String ref = generateUniqueRef("CAT");
        CateringEnquiry enquiry = new CateringEnquiry();
        enquiry.setReferenceNumber(ref);
        enquiry.setCustomerName(request.getCustomerName());
        enquiry.setPhone(request.getPhone());
        enquiry.setEmail(request.getEmail());
        enquiry.setEventDate(request.getEventDate());
        enquiry.setOccasionType(request.getOccasionType());
        enquiry.setGuestRange(request.getGuestRange());
        enquiry.setVenueAddress(request.getVenueAddress());
        enquiry.setJainPreference(request.getJainPreference());
        enquiry.setRequirements(request.getRequirements());
        enquiry.setStatus(CateringEnquiry.EnquiryStatus.NEW);

        CateringEnquiry saved = repository.save(enquiry);
        log.info("New catering enquiry: {} for {} on {}", ref, request.getOccasionType(), request.getEventDate());

        if (request.getEmail() != null && !request.getEmail().isBlank()) {
            emailService.sendCateringEnquiryAck(saved);
        }
        emailService.notifyRestaurantOfCatering(saved);
        return CateringEnquiryResponse.from(saved);
    }

    @Transactional(readOnly = true)
    public CateringEnquiryResponse getByReference(String ref) {
        return CateringEnquiryResponse.from(
            repository.findByReferenceNumber(ref)
                .orElseThrow(() -> new ResourceNotFoundException("Enquiry not found: " + ref))
        );
    }

    public CateringEnquiryResponse updateStatus(Long id, CateringEnquiry.EnquiryStatus status, Integer quotedPrice) {
        CateringEnquiry e = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Enquiry not found: " + id));
        e.setStatus(status);
        if (quotedPrice != null) e.setQuotedPricePerPlate(quotedPrice);
        return CateringEnquiryResponse.from(repository.save(e));
    }

    public CateringEnquiryResponse addInternalNote(Long id, String note) {
        CateringEnquiry e = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Enquiry not found: " + id));
        e.setInternalNotes(note);
        return CateringEnquiryResponse.from(repository.save(e));
    }

    @Transactional(readOnly = true)
    public Page<CateringEnquiryResponse> getAllEnquiries(Pageable pageable) {
        return repository.findAll(pageable).map(CateringEnquiryResponse::from);
    }

    @Transactional(readOnly = true)
    public Page<CateringEnquiryResponse> getByStatus(CateringEnquiry.EnquiryStatus status, Pageable pageable) {
        return repository.findByStatus(status, pageable).map(CateringEnquiryResponse::from);
    }

    @Transactional(readOnly = true)
    public List<CateringEnquiryResponse> getByPhone(String phone) {
        return repository.findByPhoneOrderByCreatedAtDesc(phone)
                .stream().map(CateringEnquiryResponse::from).toList();
    }

    private String generateUniqueRef(String prefix) {
        String ref;
        do {
            ref = prefix + "-" + (System.currentTimeMillis() % 1_000_000);
        } while (repository.existsByReferenceNumber(ref));
        return ref;
    }
}
