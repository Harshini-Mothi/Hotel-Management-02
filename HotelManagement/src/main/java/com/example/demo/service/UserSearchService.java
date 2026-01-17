package com.example.demo.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Booking;
import com.example.demo.entity.Room;
import com.example.demo.repository.BookingRepository;
import com.example.demo.repository.RoomRepository;


@Service
public class UserSearchService {

    private final RoomRepository roomRepo;
    private final BookingRepository bookingRepo;

    public UserSearchService(RoomRepository roomRepo,
                             BookingRepository bookingRepo) {
        this.roomRepo = roomRepo;
        this.bookingRepo = bookingRepo;
    }

    // 1. Search available rooms for date range
    public List<Room> searchAvailableRooms(
            LocalDate start, LocalDate end) {

        List<Booking> bookings =
                bookingRepo.findByCheckInLessThanEqualAndCheckOutGreaterThanEqual(
                        end, start);

        List<Integer> bookedRoomIds = bookings.stream()
                .map(b -> b.getRoom().getRoomId())
                .toList();

        return roomRepo.findAll().stream()
                .filter(r -> !bookedRoomIds.contains(r.getRoomId()))
                .toList();
    }

    // 2. Search by room type
    public List<Room> searchByRoomType(String roomType) {
        return roomRepo.findByRoomType(roomType);
    }

    // 3. Search by price range
    public List<Room> searchByPrice(Double min, Double max) {
        return roomRepo.findByPriceBetween(min, max);
    }

    // 5. Combined search
    public List<Room> combinedSearch(
            String roomType, Double min, Double max) {

        return roomRepo.findByRoomTypeAndPriceBetween(roomType, min, max);
    }

    // 4. Booking history (customer)
    public List<Booking> bookingHistory(
            String userId, LocalDate start, LocalDate end) {

        return bookingRepo.findByCustomer_UserIdAndCheckInBetween(
                userId, start, end);
    }
}
