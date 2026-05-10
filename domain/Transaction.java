package HotelManagement.domain;

import HotelManagement.domain.TransactionStatus;

public class Transaction {
    private String id;
    private String bookingId;
    private long amount;
    private String currency;
    private TransactionStatus status;
    private String providerRef;

    public Transaction(String id, String bookingId, long amount,
                       String currency, TransactionStatus status, String providerRef) {
        this.id = id;
        this.bookingId = bookingId;
        this.amount = amount;
        this.currency = currency;
        this.status = status;
        this.providerRef = providerRef;
    }
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public long getAmount() {
        return amount;
    }
    public void setAmount(long amount) {
        this.amount = amount;
    }
    public String getCurrency() {
        return currency;
    }
    public void setCurrency(String currency) {
        this.currency = currency;
    }
    public TransactionStatus getStatus() {
        return status;
    }
    public void setStatus(TransactionStatus status) {
        this.status = status;
    }
    public String getProviderRef() {
        return providerRef;
    }
    public void setProviderRef(String providerRef) {
        this.providerRef = providerRef;
    }
    @Override
    public String toString() {
        return "Transaction{" +
                "id='" + id + '\'' +
                ", bookingId='" + bookingId + '\'' +
                ", amount=" + amount +
                ", status=" + status +
                '}';
    }
}
