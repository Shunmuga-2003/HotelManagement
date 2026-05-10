package HotelManagement.repository.Implementation;

import HotelManagement.domain.Booking;
import HotelManagement.domain.BookingStatus;
import HotelManagement.repository.BookingRepository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class BookingRepositoryImpl implements BookingRepository {
    Map<String,Booking> bookingMap=new ConcurrentHashMap<>();
    @Override
    public Booking save(Booking booking) {
        bookingMap.put(booking.getId(),booking);
        return booking;
    }

    @Override
    public List<Booking> findByUser(String userId) {
        return bookingMap.values().stream().filter(booking -> booking.getUserId().equals(userId)).toList();
    }

    @Override
    public Optional<Booking> findByBookingId(String bookingId) {
        return Optional.ofNullable(bookingMap.get(bookingId));
    }

    @Override
    public int countConfirmedBookings(String hotelId, String roomTypeId, long dateUtc) {
        return (int) bookingMap.values().stream()
                .filter(booking -> booking.getHotelId().equals(hotelId))
                .filter(booking -> booking.getRoomTypeId().equals(roomTypeId))
                .filter(booking -> booking.getBookingStatus() == BookingStatus.CONFIRMED)
                .filter(booking -> dateUtc >= booking.getCheckInDateUtc() && dateUtc < booking.getCheckOutDateUtc())
                .count();
    }

    @Override
    public int countHeldBookings(String hotelId, String roomTypeId, long dateUtc, long nowUtc) {
        return (int) bookingMap.values().stream()
                .filter(booking -> booking.getHotelId().equals(hotelId))
                .filter(booking -> booking.getRoomTypeId().equals(roomTypeId))
                .filter(booking -> booking.getBookingStatus() == BookingStatus.HELD)
                .filter(booking -> dateUtc >= booking.getCheckInDateUtc() && dateUtc < booking.getCheckOutDateUtc())
                .filter(booking -> booking.getHoldExpiresAt() > nowUtc) // not expired
                .count();
    }

    @Override
    public int countCheckedInBookings(String hotelId, String roomTypeId, long dateUtc) {
        return (int) bookingMap.values().stream()
                .filter(booking -> booking.getHotelId().equals(hotelId))
                .filter(booking -> booking.getRoomTypeId().equals(roomTypeId))
                .filter(booking -> booking.getBookingStatus() == BookingStatus.CHECKED_IN)
                .filter(booking -> dateUtc >= booking.getCheckInDateUtc() && dateUtc < booking.getCheckOutDateUtc())
                .count();
    }
}
