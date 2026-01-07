package com.example.hotel.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.hotel.entity.Reservation;
public interface ReservationRepository extends JpaRepository<Reservation, Long> {
} 
