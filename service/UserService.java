package HotelManagement.service;

import HotelManagement.domain.Booking;
import HotelManagement.repository.BookingRepository;

import java.util.List;

public class UserService {
    private BookingRepository bookingRepository;

    public UserService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }
    public List<Booking> listUserBookings(String userId){
        return bookingRepository.findByUser(userId);
    }
}
