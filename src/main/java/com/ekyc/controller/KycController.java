package com.ekyc.controller;

import com.ekyc.dto.KycProfileDto;
import com.ekyc.service.KycService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/kyc")
public class KycController {

    // construction injection
    private final KycService kycService;
    public KycController(KycService kycService) {
        this.kycService = kycService;
    }




    // POST /api/kyc/submit  -> user submits or updates KYC
    @PostMapping("/submit")
    public ResponseEntity<KycProfileDto> submitKyc(@RequestBody KycProfileDto dto) {
        KycProfileDto saved = kycService.submitKyc(dto);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);   // 201
    }



    // GET /api/kyc/{userId}  -> get current KYC info for a user
    @GetMapping("/{userId}")
    public ResponseEntity<KycProfileDto> getKyc(@PathVariable String userId) {
        KycProfileDto dto = kycService.getKycByUserId(userId);
        return ResponseEntity.ok(dto);                            // 200
    }
}
