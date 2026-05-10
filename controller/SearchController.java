package HotelManagement.controller;




import HotelManagement.domain.DateRange;
import HotelManagement.domain.Hotel;
import HotelManagement.domain.RoomTypeAvailability;
import HotelManagement.domain.SearchFilter;
import HotelManagement.service.SearchService;

import java.util.List;

public class SearchController {
    private SearchService searchService;

    public SearchController(SearchService searchService) {
        this.searchService = searchService;
    }

    public List<Hotel> searchHotels(SearchFilter filter) {
        return searchService.searchHotels(filter);
    }

    public List<RoomTypeAvailability> getAvailability(String hotelId, DateRange range) {
        return searchService.getAvailability(hotelId, range);
    }
}

