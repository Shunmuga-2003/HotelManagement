package HotelManagement.repository;

import HotelManagement.domain.CancellationPolicy;

import java.util.Optional;

public interface CancellationRepository{
    CancellationPolicy save(CancellationPolicy policy);

    Optional<CancellationPolicy> findById(String policyId);
}
