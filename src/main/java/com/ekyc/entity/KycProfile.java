package com.ekyc.entity;

import com.ekyc.model.KycStatus;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "kyc_profiles")
public class KycProfile {

    @Id
    private String id;

    @Field("user_id")
    private String userId;          // link to User.id

    @Field("full_name")
    private String fullName;

    @Field("dob")
    private String dateOfBirth;     // for now store as ISO string "2000-01-01"

    @Field("address")
    private String address;

    @Field("id_type")
    private String idType;          // e.g. "AADHAAR", "PAN"

    @Field("id_number")
    private String idNumber;        // e.g. PAN number

    @Field("status")
    private KycStatus status = KycStatus.PENDING;

    @Field("remarks")
    private String remarks;         // optional: reason for rejection, notes

    @Field("created_at")
    private String createdAt = java.time.Instant.now().toString();

    @Field("updated_at")
    private String updatedAt = java.time.Instant.now().toString();

    public KycProfile() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(String dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getIdType() { return idType; }
    public void setIdType(String idType) { this.idType = idType; }

    public String getIdNumber() { return idNumber; }
    public void setIdNumber(String idNumber) { this.idNumber = idNumber; }

    public KycStatus getStatus() { return status; }
    public void setStatus(KycStatus status) { this.status = status; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    public String getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }
}
