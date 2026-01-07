package com.example.hotel.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.hotel.entity.Room;
public interface RoomRepository extends JpaRepository<Room, Long> {
    List<Room> findByAvailableTrue();
} 
