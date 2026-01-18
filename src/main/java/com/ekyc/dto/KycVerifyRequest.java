package com.ekyc.dto;

import com.ekyc.model.KycStatus;

public class KycVerifyRequest {

    private String userId;
    private KycStatus status;   // VERIFIED or REJECTED
    private String remarks;     // reason or note







    public KycVerifyRequest() {}

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public KycStatus getStatus() { return status; }
    public void setStatus(KycStatus status) { this.status = status; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
}
