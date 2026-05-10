package HotelManagement.service;
import HotelManagement.domain.DateRange;
import HotelManagement.domain.NightlyPrice;
import HotelManagement.domain.RoomType;
import HotelManagement.domain.SeasonalPrice;
import HotelManagement.repository.RoomTypeRepository;
import HotelManagement.repository.SeasonalPriceRepository;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
public class PricingService {
    private RoomTypeRepository roomTypeRepository;
    private SeasonalPriceRepository seasonalPriceRepository;
    public PricingService(RoomTypeRepository roomTypeRepository, SeasonalPriceRepository seasonalPriceRepository) {
        this.roomTypeRepository = roomTypeRepository;
        this.seasonalPriceRepository = seasonalPriceRepository;
    }
    public List<NightlyPrice> reteStay(String hotelId, String roomTypeId, DateRange range){
        Optional<RoomType> roomTypeOptional=roomTypeRepository.findById(roomTypeId);
        if(roomTypeOptional.isEmpty()){
            return Collections.emptyList();
        }
        RoomType roomType=roomTypeOptional.get();
        long basePrice= Long.parseLong(roomType.getBasePrice());
        List<NightlyPrice> nightlyPrices = new ArrayList<>();
        for (long dateUtc = range.getCheckInDate(); dateUtc < range.getCheckOutDate(); dateUtc += 86400000) {
            // Check for seasonal price, fallback to basePrice
            Optional<SeasonalPrice> seasonalPriceOpt = seasonalPriceRepository.findByKey(hotelId, roomTypeId, dateUtc);
            long price = seasonalPriceOpt.map(SeasonalPrice::getPriceMinor).orElse(basePrice);
            nightlyPrices.add(new NightlyPrice(dateUtc, price));
        }
        return nightlyPrices;
    }
    public long computeTotal(List<NightlyPrice> nightly) {
        return nightly.stream()
                .mapToLong(NightlyPrice::getPriceMinor)
                .sum();
    }
    public double computeAveragePricePerNight(List<NightlyPrice> nightly, int numberOfNights) {
        if (numberOfNights == 0) {
            return 0.0;
        }
        return (double) computeTotal(nightly) / numberOfNights;
    }
}
