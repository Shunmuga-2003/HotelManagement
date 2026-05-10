package HotelManagement.repository;

import HotelManagement.domain.Hotel;

import java.util.List;
import java.util.Optional;

public interface HotelRepository {
     Hotel add(Hotel hotel);
     Optional<Hotel> findById(String hotelId);
     List<Hotel> findByLocation(String city,String country);

}
