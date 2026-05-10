package HotelManagement.repository;

import HotelManagement.domain.Room;

import java.util.List;

public interface RoomRepository {
    Room save(Room room);
    List<Room> findByHotelAndType(String hotelId, String roomTypeId);
}
