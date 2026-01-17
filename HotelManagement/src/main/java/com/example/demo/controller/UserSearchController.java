package com.example.demo.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Booking;
import com.example.demo.entity.Room;
import com.example.demo.service.UserSearchService;

@RestController
@RequestMapping("/api/search")
public class UserSearchController {

    private final UserSearchService service;

    public UserSearchController(UserSearchService service) {
        this.service = service;
    }

    // 1. Search available rooms by date range
    @GetMapping("/rooms/available")
    public List<Room> availableRooms(
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate) {

        return service.searchAvailableRooms(startDate, endDate);
    }

    // 2. Search rooms by type
    @GetMapping("/rooms/type")
    public List<Room> byRoomType(@RequestParam String roomType) {
        return service.searchByRoomType(roomType);
    }

    // 3. Search rooms by price range
    @GetMapping("/rooms/price")
    public List<Room> byPrice(
            @RequestParam Double min,
            @RequestParam Double max) {

        return service.searchByPrice(min, max);
    }

    // 5. Combined search
    @GetMapping("/rooms/combined")
    public List<Room> combined(
            @RequestParam String roomType,
            @RequestParam Double min,
            @RequestParam Double max) {

        return service.combinedSearch(roomType, min, max);
    }

    // 4. Customer booking history
    @GetMapping("/bookings/history")
    public List<Booking> history(
            @RequestParam String userId,
            @RequestParam LocalDate startDate,
            @RequestParam LocalDate endDate) {

        return service.bookingHistory(userId, startDate, endDate);
    }
}
