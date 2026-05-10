package HotelManagement.domain;

public class SearchFilter {
    private String city;
    private String country;
    private Long minPrice;
    private Long maxPrice;
    private Long checkInTimeUtc;
    private Long checkOutTimeUtc;

    public SearchFilter(String city, String country, Long minPrice, Long maxPrice, Long checkInTimeUtc, Long checkOutTimeUtc) {
        this.city = city;
        this.country = country;
        this.minPrice = minPrice;
        this.maxPrice = maxPrice;
        this.checkInTimeUtc = checkInTimeUtc;
        this.checkOutTimeUtc = checkOutTimeUtc;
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
    public Long getMinPrice() {
        return minPrice;
    }
    public void setMinPrice(Long minPrice) {
        this.minPrice = minPrice;
    }
    public Long getMaxPrice() {
        return maxPrice;
    }
    public void setMaxPrice(Long maxPrice) {
        this.maxPrice = maxPrice;
    }
    public Long getCheckInTimeUtc() {
        return checkInTimeUtc;
    }
    public void setCheckInTimeUtc(Long checkInTimeUtc) {
        this.checkInTimeUtc = checkInTimeUtc;
    }
    public Long getCheckOutTimeUtc() {
        return checkOutTimeUtc;
    }
    public void setCheckOutTimeUtc(Long checkOutTimeUtc) {
        this.checkOutTimeUtc = checkOutTimeUtc;
    }
}
