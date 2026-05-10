package HotelManagement.service;

import HotelManagement.domain.*;
import HotelManagement.repository.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class BookingService {
    private BookingRepository bookingRepository;
    private HotelRepository hotelRepository;
    private RoomTypeRepository roomTypeRepository;
    private UserRepository userRepository;
    private InventoryService inventoryService;
    private PricingService pricingService;
    private PolicyService policyService;
    private CancellationRepository cancellationPolicyRepository;
    private TransactionService transactionService;

    private static final long HOLD_TTL_MS = 15 * 60 * 1000;

    public BookingService(BookingRepository bookingRepository, HotelRepository hotelRepository, RoomTypeRepository roomTypeRepository,
                          UserRepository userRepository, InventoryService inventoryService,
                          PricingService pricingService, PolicyService policyService, CancellationRepository cancellationPolicyRepository,
                          TransactionService transactionService) {
        this.bookingRepository = bookingRepository;
        this.hotelRepository = hotelRepository;
        this.roomTypeRepository = roomTypeRepository;
        this.userRepository = userRepository;
        this.inventoryService = inventoryService;
        this.pricingService = pricingService;
        this.policyService = policyService;
        this.cancellationPolicyRepository = cancellationPolicyRepository;
        this.transactionService = transactionService;
    }
    public Booking createBooking(String userId, String hotelId, String roomTypeId, DateRange range, long expectedTotalPrice){
        Optional<User> userOptional=userRepository.findByUserId(userId);
        if(userOptional.isEmpty()){
            throw new IllegalArgumentException("Thus the user was not found");
        }
        //validate roomType

        Optional<RoomType> roomTypeOptional=roomTypeRepository.findById(roomTypeId);
        if(roomTypeOptional.isEmpty()){
            throw new IllegalArgumentException("Thus the roomType was not found");
        }

        //if the checkoutdate was first and checkindate was last
        if(range.getCheckInDate()>=range.getCheckOutDate()){
            throw new IllegalArgumentException("Please give the correct date range");
        }
        if(!inventoryService.checkAvailability(hotelId,roomTypeId,range,1)){
            throw new IllegalStateException("No available rooms was there");
        }
        List<NightlyPrice> nightlyPriceList=pricingService.reteStay(hotelId,roomTypeId,range);
        if(nightlyPriceList.isEmpty()){
            throw new IllegalStateException("Could not fetch prices");
        }
        long calculateTotalPrice=pricingService.computeTotal(nightlyPriceList);
        long now=System.currentTimeMillis();
        String bookingId= UUID.randomUUID().toString();
        Booking booking=new Booking(bookingId,userId,hotelId,roomTypeId, range.getCheckInDate(), range.getCheckOutDate(), nightlyPriceList,calculateTotalPrice,TransactionStatus.PENDING,0,BookingStatus.CREATED,0,0,now,0);
        bookingRepository.save(booking);
        return  booking;
    }
    public void cancelBooking(String bookingId,String userId){
        Optional<Booking> bookingOpt = bookingRepository.findByBookingId(bookingId);
        if(bookingOpt.isEmpty()){
            throw new IllegalArgumentException("Booking not found: "+ bookingId);
        }
        Booking booking=bookingOpt.get();
        if(!booking.getUserId().equals(userId)){
            throw new IllegalArgumentException("User does not found for this"+ userId);
        }
        if(!BookingStateHandler)

    }
}
