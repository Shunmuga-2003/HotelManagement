package HotelManagement.repository.Implementation;

import HotelManagement.domain.Room;
import HotelManagement.repository.RoomRepository;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class RoomRepositoryImpl implements RoomRepository {
    private Map<String,Room> roomMap=new ConcurrentHashMap<>();
    @Override
    public Room save(Room room) {
        roomMap.put(room.getId(),room);
        return room;
    }
    @Override
    public List<Room> findByHotelAndType(String hotelId, String roomTypeId) {
        return roomMap.values().stream().filter(room -> room.getHotelId().equals(hotelId) &&
                room.getRoomTypeId().equals(roomTypeId)).filter(Room::isActive).collect(Collectors.toList());
    }
}
