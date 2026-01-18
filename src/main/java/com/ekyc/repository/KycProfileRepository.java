package com.ekyc.repository;

import com.ekyc.entity.KycProfile;
import com.ekyc.model.KycStatus;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface KycProfileRepository extends MongoRepository<KycProfile, String> {

    Optional<KycProfile> findByUserId(String userId);

    List<KycProfile> findByStatus(KycStatus status);
}
