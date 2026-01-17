package com.example.demo.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, String> {

    // 4. Search bookings by date (customer history)
    List<Booking> findByCustomer_UserIdAndCheckInBetween(
            String userId, LocalDate start, LocalDate end);

    // Used for availability search
    List<Booking> findByCheckInLessThanEqualAndCheckOutGreaterThanEqual(
            LocalDate end, LocalDate start);
}
