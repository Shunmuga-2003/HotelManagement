package HotelManagement.repository;

import HotelManagement.domain.Transaction;

import java.util.Optional;

public interface TransactionalRepostiory {
    Transaction save(Transaction transaction);

    Optional<Transaction> findByProviderRef(String providerRef);
}
