package HotelManagement.repository.Implementation;

import HotelManagement.domain.CancellationPolicy;
import HotelManagement.repository.CancellationRepository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class CancellationRepositoryImpl  implements CancellationRepository {
    private Map<String, CancellationPolicy> policies = new ConcurrentHashMap<>();

    @Override
    public CancellationPolicy save(CancellationPolicy policy) {
        policies.put(policy.getId(), policy);
        return policy;
    }

    @Override
    public Optional<CancellationPolicy> findById(String policyId) {
        return Optional.ofNullable(policies.get(policyId));
    }
}
