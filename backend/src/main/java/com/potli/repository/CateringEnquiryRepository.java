package com.potli.repository;

import com.potli.model.CateringEnquiry;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CateringEnquiryRepository extends JpaRepository<CateringEnquiry, Long> {

    Optional<CateringEnquiry> findByReferenceNumber(String referenceNumber);

    boolean existsByReferenceNumber(String referenceNumber);

    Page<CateringEnquiry> findByStatus(CateringEnquiry.EnquiryStatus status, Pageable pageable);

    List<CateringEnquiry> findByPhoneOrderByCreatedAtDesc(String phone);

    Page<CateringEnquiry> findByOccasionType(CateringEnquiry.OccasionType type, Pageable pageable);
}
