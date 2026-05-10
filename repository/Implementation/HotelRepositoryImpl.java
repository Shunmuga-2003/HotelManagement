package HotelManagement.repository.Implementation;

import HotelManagement.domain.Hotel;
import HotelManagement.repository.HotelRepository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class HotelRepositoryImpl implements HotelRepository {
    private Map<String ,Hotel> hotelMap=new ConcurrentHashMap<>();
    @Override
    public Hotel add(Hotel hotel) {
        hotelMap.put(hotel.getId(),hotel);
        return hotel;
    }
    @Override
    public Optional<Hotel> findById(String hotelId) {
        return Optional.of(hotelMap.get(hotelId));
    }
    @Override
    public List<Hotel> findByLocation(String city,String country) {
        return hotelMap.values().stream().filter(hotel -> hotel.getCity().equals(city) &&
                hotel.getCountry().equals(country)).filter(Hotel::isActive).collect(Collectors.toList());
    }
}
