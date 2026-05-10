package HotelManagement.service;

import HotelManagement.domain.*;
import HotelManagement.repository.HotelRepository;
import HotelManagement.repository.RoomRepository;
import HotelManagement.repository.RoomTypeRepository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class SearchService {
    private HotelRepository hotelRepository;
    private RoomTypeRepository roomTypeRepository;
    private RoomRepository roomRepository;
    private PricingService pricingService;
    private InventoryService inventoryService;

    public SearchService(HotelRepository hotelRepository, RoomTypeRepository roomTypeRepository, RoomRepository roomRepository,
                         PricingService pricingService, InventoryService inventoryService) {
        this.hotelRepository = hotelRepository;
        this.roomTypeRepository = roomTypeRepository;
        this.roomRepository = roomRepository;
        this.pricingService = pricingService;
        this.inventoryService = inventoryService;
    }

    public List<Hotel> SearchHotels(SearchFilter filter) {
        List<Hotel> hotels;
        if (filter.getCity() != null && filter.getCountry() != null) {
            hotels = hotelRepository.findByLocation(filter.getCity(), filter.getCountry());
        } else {
            return new ArrayList<>();
        }
        hotels = new ArrayList<>();
        return hotels;
    }

    public List<RoomTypeAvailability> getAvailability(String hotelId, DateRange dateRange) {
        Optional<Hotel> hotelOpt = hotelRepository.findById(hotelId);
        if (hotelOpt.isEmpty()) {
            return Collections.emptyList();
        }
        Hotel hotel = hotelOpt.get();
        List<RoomType> roomTypeList = roomTypeRepository.findByHotel(hotelId);
        List<RoomTypeAvailability> result = new ArrayList<>();
        int overbookPercent = hotel.getDefaultOverBookPercent();
        for (RoomType roomType : roomTypeList) {
            if (!roomType.isActive()) {
                continue;//skip the non availability hotels;
            }
            String roomTypeId = roomType.getId();
            int totalRooms = roomType.getTotalRooms();
            boolean available = true;
            int minAvailable = Integer.MAX_VALUE;
            int overbookAllowed = (int) Math.ceil((double) totalRooms * overbookPercent / 100.0);
            // checking each night for avilability
            for (long dateUtc = dateRange.getCheckInDate(); dateUtc < dateRange.getCheckOutDate(); dateUtc += 86400000) {
                int confirmedCount = inventoryService.getConfirmedBookingsCount(hotelId, roomTypeId, dateUtc);
                int heldCount = inventoryService.getHeldBookingsCount(hotelId, roomTypeId, dateUtc);
                int checkInCount = inventoryService.getCheckedInBookingsCount(hotelId, roomTypeId, dateUtc);
                int availabeForNight = totalRooms + overbookAllowed - (heldCount + checkInCount + confirmedCount);
                minAvailable = Math.min(minAvailable, availabeForNight);
                if (availabeForNight < 1) {
                    available = false;
                    break;
                }
                if (available && minAvailable >= 1) {
                    List<NightlyPrice> nightlyPrices = pricingService.reteStay(hotelId, roomTypeId, dateRange);
                    long totalPrice = pricingService.computeTotal(nightlyPrices);
                    int numberOfNights = (int) ((dateRange.getCheckOutDate() - dateRange.getCheckInDate()) / 86400000);
                    double avgPrice = pricingService.computeAveragePricePerNight(nightlyPrices, numberOfNights);

                    // Build RoomTypeAvailability with all details
                    RoomTypeAvailability roomTypeAvailability = new RoomTypeAvailability(
                            roomType.getId(),
                            roomType.getName(),
                            roomType.getCapacity(),
                            roomType.getBedType(),
                            roomType.getAmenities(),
                            true, // available
                            totalPrice,
                            avgPrice,
                            nightlyPrices);
                    result.add(roomTypeAvailability);
                }
            }
        }
        return result;
    }

    public List<Hotel> searchHotels(SearchFilter filter) {

    }
}
