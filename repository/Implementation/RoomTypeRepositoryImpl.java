package HotelManagement.repository.Implementation;

import HotelManagement.domain.RoomType;
import HotelManagement.repository.RoomTypeRepository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class RoomTypeRepositoryImpl implements RoomTypeRepository {
    private Map<String,RoomType> roomTypeMap=new ConcurrentHashMap<>();

    @Override
    public RoomType save(RoomType roomType) {
        roomTypeMap.put(roomType.getId(),roomType);
        return roomType;
    }

    @Override
    public Optional<RoomType> findById(String roomTypeId) {
        return Optional.ofNullable(roomTypeMap.get(roomTypeId));
    }

    @Override
    public List<RoomType> findByHotel(String hotelId) {
        return roomTypeMap.values().stream().filter(roomType -> roomType.getHotelId().equals(hotelId)).
                filter(RoomType::isActive).collect(Collectors.toList());
    }
}
