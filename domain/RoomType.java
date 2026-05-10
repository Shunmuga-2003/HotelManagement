package HotelManagement.domain;

import java.util.ArrayList;
import java.util.List;

public class RoomType {
    private String id;
    private String hotelId;
    private String name;
    private int capacity;
    private String bedType;
    private List<String> amenities;
    private int totalRooms;
    private boolean isActive;
    private String basePrice;
    private long createdAt;

    public RoomType(String id, String hotelId, String name, int capacity, String bedType, List<String> amenities,
                    int totalRooms, boolean isActive,String basePrice, long createdAt) {
        this.id = id;
        this.hotelId = hotelId;
        this.name = name;
        this.capacity = capacity;
        this.bedType = bedType;
        this.amenities =new ArrayList<>();
        this.totalRooms = totalRooms;
        this.isActive = isActive;
        this.basePrice=basePrice;
        this.createdAt = createdAt;
    }
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getHotelId() {
        return hotelId;
    }
    public void setHotelId(String hotelId) {
        this.hotelId = hotelId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getCapacity() {
        return capacity;
    }
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
    public String getBedType() {
        return bedType;
    }
    public void setBedType(String bedType) {
        this.bedType = bedType;
    }
    public List<String> getAmenities() {
        return amenities;
    }
    public void setAmenities(List<String> amenities) {
        this.amenities = amenities;
    }
    public int getTotalRooms() {
        return totalRooms;
    }
    public void setTotalRooms(int totalRooms) {
        this.totalRooms = totalRooms;
    }
    public boolean isActive() {
        return isActive;
    }
    public void setActive(boolean active) {
        isActive = active;
    }
    public long getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }
    public String getBasePrice() {
        return basePrice;
    }
    public void setBasePrice(String basePrice) {
        this.basePrice = basePrice;
    }

    @Override
    public String toString() {
        return "RoomType{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", capacity=" + capacity +
                ", bedType='" + bedType + '\'' +
                ", basePrice=" + basePrice +
                ", totalRooms=" + totalRooms +
                '}';
    }
}
