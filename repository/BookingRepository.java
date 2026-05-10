package HotelManagement.repository;

import HotelManagement.domain.Booking;

import java.util.List;
import java.util.Optional;

public interface BookingRepository {
    Booking save(Booking booking);
    List<Booking> findByUser(String userId);
    Optional<Booking> findByBookingId(String bookingId);
    int countConfirmedBookings(String hotelId, String roomTypeId, long dateUtc);
    //Hotel has 10 Deluxe rooms
    //countConfirmedBookings = 8
    //→ only 2 rooms left to book
    int countHeldBookings(String hotelId, String roomTypeId, long dateUtc, long nowUtc);
    //Hotel has 10 Deluxe rooms
    //countConfirmedBookings = 8
    //countHeldBookings      = 2  (someone is currently on payment page)
    //→ 0 rooms available
    int countCheckedInBookings(String hotelId, String roomTypeId, long dateUtc);
    //Receptionist dashboard shows:
    //countCheckedInBookings = 7
    //→ 7 guests are currently staying in the hotel
}
