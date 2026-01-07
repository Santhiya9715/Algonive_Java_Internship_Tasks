package com.example.hotel.entity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Reservation {
	   @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @ManyToOne
	    private Room room;

	    @ManyToOne
	    private Customer customer;

	    private LocalDate checkIn;
	    private LocalDate checkOut;
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public Room getRoom() {
			return room;
		}
		public void setRoom(Room room) {
			this.room = room;
		}
		public Customer getCustomer() {
			return customer;
		}
		public void setCustomer(Customer customer) {
			this.customer = customer;
		}
		public LocalDate getCheckIn() {
			return checkIn;
		}
		public void setCheckIn(LocalDate checkIn) {
			this.checkIn = checkIn;
		}
		public LocalDate getCheckOut() {
			return checkOut;
		}
		public void setCheckOut(LocalDate checkOut) {
			this.checkOut = checkOut;
		}
	}


