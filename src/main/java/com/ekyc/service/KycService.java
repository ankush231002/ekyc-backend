package com.ekyc.service;

import com.ekyc.dto.KycProfileDto;
import com.ekyc.dto.KycVerifyRequest;
import com.ekyc.entity.KycProfile;
import com.ekyc.model.KycStatus;
import com.ekyc.repository.KycProfileRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class KycService {

    private final KycProfileRepository kycProfileRepository;

    public KycService(KycProfileRepository kycProfileRepository) {
        this.kycProfileRepository = kycProfileRepository;
    }

    // submit or update KYC for a user
    public KycProfileDto submitKyc(KycProfileDto dto) {
        // if KYC already exists for this user, update it; else create new
        KycProfile profile = kycProfileRepository.findByUserId(dto.getUserId())
                .orElse(new KycProfile());

        profile.setUserId(dto.getUserId());
        profile.setFullName(dto.getFullName());
        profile.setDateOfBirth(dto.getDateOfBirth());
        profile.setAddress(dto.getAddress());
        profile.setIdType(dto.getIdType());
        profile.setIdNumber(dto.getIdNumber());
        profile.setStatus(KycStatus.PENDING);    // whenever submitted, go back to PENDING
        profile.setRemarks(null);                // clear old remarks
        profile.setUpdatedAt(Instant.now().toString());

        KycProfile saved = kycProfileRepository.save(profile);
        return toDto(saved);
    }

    // check current KYC status for a user
    public KycProfileDto getKycByUserId(String userId) {
        KycProfile profile = kycProfileRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("KYC not found for user " + userId));
        return toDto(profile);
    }

    // later we will add: adminVerify(userId, status, remarks)

    private KycProfileDto toDto(KycProfile profile) {
        KycProfileDto dto = new KycProfileDto();
        dto.setId(profile.getId());
        dto.setUserId(profile.getUserId());
        dto.setFullName(profile.getFullName());
        dto.setDateOfBirth(profile.getDateOfBirth());
        dto.setAddress(profile.getAddress());
        dto.setIdType(profile.getIdType());
        dto.setIdNumber(profile.getIdNumber());
        dto.setStatus(profile.getStatus());
        dto.setRemarks(profile.getRemarks());
        dto.setCreatedAt(profile.getCreatedAt());
        dto.setUpdatedAt(profile.getUpdatedAt());
        return dto;
    }

// ... existing imports and class

    // Admin: verify or reject KYC
    public KycProfileDto verifyKyc(KycVerifyRequest request) {
        // find existing KYC for user
        KycProfile profile = kycProfileRepository.findByUserId(request.getUserId())
                .orElseThrow(() -> new RuntimeException("KYC not found for user " + request.getUserId()));

        // update status and remarks
        profile.setStatus(request.getStatus());
        profile.setRemarks(request.getRemarks());
        profile.setUpdatedAt(Instant.now().toString());

        KycProfile saved = kycProfileRepository.save(profile);
        return toDto(saved);
    }

}
