package com.example.hotel.service;
import com.example.hotel.entity.Customer;
import com.example.hotel.entity.Reservation;
import com.example.hotel.entity.Room;
import com.example.hotel.repository.CustomerRepository;
import com.example.hotel.repository.ReservationRepository;
import com.example.hotel.repository.RoomRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
@Service
public class ReservationService {
	 private final ReservationRepository reservationRepo;
	    private final RoomRepository roomRepo;
	    private final CustomerRepository customerRepo;

	    public ReservationService(ReservationRepository reservationRepo,
	                              RoomRepository roomRepo,
	                              CustomerRepository customerRepo) {
	        this.reservationRepo = reservationRepo;
	        this.roomRepo = roomRepo;
	        this.customerRepo = customerRepo;
	    }

	    @Transactional
	    public Reservation bookRoom(Long roomId, Customer customer, Reservation reservation) {

	        Room room = roomRepo.findById(roomId)
	                .orElseThrow(() -> new RuntimeException("Room not found"));

	        if (!room.isAvailable()) {
	            throw new RuntimeException("Room is not available");
	        }

	        room.setAvailable(false);
	        roomRepo.save(room);

	        Customer savedCustomer = customerRepo.save(customer);

	        reservation.setRoom(room);
	        reservation.setCustomer(savedCustomer);

	        return reservationRepo.save(reservation);
	    }

	    @Transactional
	    public void cancelReservation(Long id) {

	        Reservation reservation = reservationRepo.findById(id)
	                .orElseThrow(() -> new RuntimeException("Reservation not found"));

	        Room room = reservation.getRoom();
	        room.setAvailable(true);
	        roomRepo.save(room);

	        reservationRepo.deleteById(id);
	    }
	}





