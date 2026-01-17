package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Room;

public interface RoomRepository extends JpaRepository<Room, Integer> {

    // 2. Search rooms by room type
    List<Room> findByRoomType(String roomType);

    // 3. Search rooms by price range
    List<Room> findByPriceBetween(Double min, Double max);

    // 5. Combined search (type + price)
    List<Room> findByRoomTypeAndPriceBetween(
            String roomType, Double min, Double max);
}
