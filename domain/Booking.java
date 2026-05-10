package HotelManagement.domain;

import java.util.ArrayList;
import java.util.List;

public class Booking {
    private String id;
    private String userId;
    private String hotelId;
    private String roomTypeId;
    private long checkInDateUtc;
    private Long checkOutDateUtc;
    private List<NightlyPrice> nightlyPriceList;
    private long totalAmount;
    private TransactionStatus transactionStatus;
    private String allocatedRoomId;
    private  BookingStatus bookingStatus;
    private long checkInTimeUtc;
    private long checkOutTimeUtc;
    private long createdAt;
    private long holdExpiresAt;
    private long updatedAt;

    public Booking(String id, String userId, String hotelId, String roomTypeId, long checkInDateUtc, Long checkOutDateUtc,
                   List<NightlyPrice> nightlyPriceList, long totalAmount, TransactionStatus transactionStatus,
                   String allocatedRoomId, BookingStatus bookingStatus, long checkInTimeUtc, long checkOutTimeUtc, long createdAt, long holdExpiresAt) {
        this.id = id;
        this.userId = userId;
        this.hotelId = hotelId;
        this.roomTypeId = roomTypeId;
        this.checkInDateUtc = checkInDateUtc;
        this.checkOutDateUtc = checkOutDateUtc;
        this.nightlyPriceList = nightlyPriceList;
        this.totalAmount = totalAmount;
        this.transactionStatus = transactionStatus;
        this.allocatedRoomId = allocatedRoomId;
        this.bookingStatus = bookingStatus;
        this.checkInTimeUtc = checkInTimeUtc;
        this.checkOutTimeUtc = checkOutTimeUtc;
        this.createdAt = createdAt;
        this.holdExpiresAt = holdExpiresAt;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getHotelId() {
        return hotelId;
    }

    public void setHotelId(String hotelId) {
        this.hotelId = hotelId;
    }

    public String getRoomTypeId() {
        return roomTypeId;
    }

    public void setRoomTypeId(String roomTypeId) {
        this.roomTypeId = roomTypeId;
    }

    public long getCheckInDateUtc() {
        return checkInDateUtc;
    }

    public void setCheckInDateUtc(long checkInDateUtc) {
        this.checkInDateUtc = checkInDateUtc;
    }

    public Long getCheckOutDateUtc() {
        return checkOutDateUtc;
    }

    public void setCheckOutDateUtc(Long checkOutDateUtc) {
        this.checkOutDateUtc = checkOutDateUtc;
    }

    public List<NightlyPrice> getNightlyPriceList() {
        return nightlyPriceList;
    }

    public void setNightlyPriceList(List<NightlyPrice> nightlyPriceList) {
        this.nightlyPriceList = nightlyPriceList;
    }

    public long getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(long totalAmount) {
        this.totalAmount = totalAmount;
    }

    public TransactionStatus getTransactionStatus() {
        return transactionStatus;
    }

    public void setTransactionStatus(TransactionStatus transactionStatus) {
        this.transactionStatus = transactionStatus;
    }

    public String getAllocatedRoomId() {
        return allocatedRoomId;
    }

    public void setAllocatedRoomId(String allocatedRoomId) {
        this.allocatedRoomId = allocatedRoomId;
    }

    public BookingStatus getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(BookingStatus bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    public long getCheckInTimeUtc() {
        return checkInTimeUtc;
    }

    public void setCheckInTimeUtc(long checkInTimeUtc) {
        this.checkInTimeUtc = checkInTimeUtc;
    }

    public long getCheckOutTimeUtc() {
        return checkOutTimeUtc;
    }

    public void setCheckOutTimeUtc(long checkOutTimeUtc) {
        this.checkOutTimeUtc = checkOutTimeUtc;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public long getUpdatedAt() {
        return updatedAt;
    }
    public void setUpdatedAt(long updatedAt) {
        this.updatedAt = updatedAt;
    }

    public long getHoldExpiresAt() {
        return holdExpiresAt;
    }

    public void setHoldExpiresAt(long holdExpiresAt) {
        this.holdExpiresAt = holdExpiresAt;
    }
}
