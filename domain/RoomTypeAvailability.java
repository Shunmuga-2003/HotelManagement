package HotelManagement.domain;

import java.util.*;
public class RoomTypeAvailability {
    private String roomTypeId;
    private String roomTyeName;//Example suite,ordinary;
    private int capacity;
    private String bedYType;
    private List<String> amenities;
    private boolean avilable;
    private long totalPrice;
    private double averagePricePerNight;
    private List<NightlyPrice> nightlyPriceList;


    public RoomTypeAvailability(String roomTypeId, String roomTyeName, int capacity, String bedYType, List<String> amenities, boolean avilable,
                                long totalPrice, double averagePricePerNight, List<NightlyPrice> nightlyPriceList) {
        this.roomTypeId = roomTypeId;
        this.roomTyeName = roomTyeName;
        this.capacity = capacity;
        this.bedYType = bedYType;
        this.amenities = new ArrayList<>();
        this.avilable = avilable;
        this.totalPrice = totalPrice;
        this.averagePricePerNight = averagePricePerNight;
        this.nightlyPriceList = new ArrayList<>();
    }

    public String getRoomTypeId() {
        return roomTypeId;
    }

    public void setRoomTypeId(String roomTypeId) {
        this.roomTypeId = roomTypeId;
    }

    public String getRoomTyeName() {
        return roomTyeName;
    }

    public void setRoomTyeName(String roomTyeName) {
        this.roomTyeName = roomTyeName;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getBedYType() {
        return bedYType;
    }

    public void setBedYType(String bedYType) {
        this.bedYType = bedYType;
    }

    public List<String> getAmenities() {
        return amenities;
    }

    public void setAmenities(List<String> amenities) {
        this.amenities = amenities;
    }

    public boolean isAvilable() {
        return avilable;
    }

    public void setAvilable(boolean avilable) {
        this.avilable = avilable;
    }

    public long getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(long totalPrice) {
        this.totalPrice = totalPrice;
    }

    public double getAveragePricePerNight() {
        return averagePricePerNight;
    }

    public void setAveragePricePerNight(double averagePricePerNight) {
        this.averagePricePerNight = averagePricePerNight;
    }

    public List<NightlyPrice> getNightlyPriceList() {
        return nightlyPriceList;
    }

    public void setNightlyPriceList(List<NightlyPrice> nightlyPriceList) {
        this.nightlyPriceList = nightlyPriceList;
    }
}
