package HotelManagement.repository.Implementation;

import HotelManagement.domain.SeasonalPrice;
import HotelManagement.repository.SeasonalPriceRepository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class SeasonalRepositoryImpl implements SeasonalPriceRepository {
    Map<String,SeasonalPrice> seasonalPriceMap=new HashMap<>();
    private String buildKey(String hotelId, String roomTypeId, long dateUtc) {
        return hotelId + ":" + roomTypeId + ":" + dateUtc;
    }

    @Override
    public SeasonalPrice upsert(SeasonalPrice price) {
        String key=buildKey(price.getHotelId(), price.getRoomTypeId(),price.getDateUtc());
        seasonalPriceMap.put(key,price);
        return price;
    }

    @Override
    public Optional<SeasonalPrice> findByKey(String hotelId, String roomTypeId, long dateUtc) {
        String key=buildKey(hotelId,roomTypeId,dateUtc);
        return Optional.ofNullable(seasonalPriceMap.get(key));
    }
}
