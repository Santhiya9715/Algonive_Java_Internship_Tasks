package com.example.hotel.controller;
import com.example.hotel.entity.Reservation;
import com.example.hotel.service.ReservationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reservations")


public class ReservationController {
	private final ReservationService service;

    public ReservationController(ReservationService service) {
        this.service = service;
    }

    @PostMapping("/book/{roomId}")
    public Reservation bookRoom(@PathVariable Long roomId,
                                @RequestBody Reservation reservation) {

        return service.bookRoom(
                roomId,
                reservation.getCustomer(),
                reservation
        );
    }

    @DeleteMapping("/cancel/{id}")
    public String cancelReservation(@PathVariable Long id) {
        service.cancelReservation(id);
        return "Reservation cancelled successfully";
    }
}






