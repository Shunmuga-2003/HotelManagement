package HotelManagement.repository.Implementation;

import HotelManagement.domain.Transaction;
import HotelManagement.repository.TransactionalRepostiory;

import java.util.Map;
import java.util.Optional;

import java.lang.*;
import java.util.concurrent.ConcurrentHashMap;

public class TransactionRepositoryImpl implements TransactionalRepostiory {
    private Map<String, Transaction> transactions = new ConcurrentHashMap<>();
    private Map<String, String> providerRefToId = new ConcurrentHashMap<>(); // providerRef -> transactionId

    @Override
    public Transaction save(Transaction transaction) {
        transactions.put(transaction.getId(), transaction);
        if (transaction.getProviderRef() != null && !transaction.getProviderRef().isEmpty()) {
            providerRefToId.put(transaction.getProviderRef(), transaction.getId());
        }
        return transaction;
    }

    @Override
    public Optional<Transaction> findByProviderRef(String providerRef) {
        String transactionId = providerRefToId.get(providerRef);
        if (transactionId == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(transactions.get(transactionId));
    }
}
