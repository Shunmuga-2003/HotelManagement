package HotelManagement.domain;

public class Hotel {
    private boolean isActive;
    private String id;
    private String name;
    private String address;
    private String city;
    private String country;
    private double latitude;
    private double longitude;
    private double rating;
    private int defaultOverBookPercent;
    private long createdAt;

    public Hotel(String id, String name,
                 String address, String city, String country, double latitude,
                 double longitude, double rating, int defaultOverBookPercent, long createdAt,boolean isActive) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.city = city;
        this.country = country;
        this.latitude = latitude;
        this.longitude = longitude;
        this.rating = rating;
        this.defaultOverBookPercent = defaultOverBookPercent;
        this.createdAt = createdAt;
        this.isActive=true;
    }
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public String getCity() {
        return city;
    }
    public void setCity(String city) {
        this.city = city;
    }
    public String getCountry() {
        return country;
    }
    public void setCountry(String country) {
        this.country = country;
    }
    public double getLatitude() {
        return latitude;
    }
    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }
    public double getLongitude() {
        return longitude;
    }
    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }
    public double getRating() {
        return rating;
    }
    public void setRating(double rating) {
        this.rating = rating;
    }
    public int  getDefaultOverBookPercent() {
        return defaultOverBookPercent;
    }
    public void setDefaultOverBookPercent(int defaultOverBookPercent) {
        this.defaultOverBookPercent = defaultOverBookPercent;
    }
    public long getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }
    public boolean isActive() {
        return isActive;
    }
    public void setActive(boolean active) {
        isActive = active;
    }

    @Override
    public String toString() {
        return "Hotel{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", country='" + country + '\'' +
                ", rating=" + rating +
                ", isActive=" + isActive +
                '}';
    }
}
