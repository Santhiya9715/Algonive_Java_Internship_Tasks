package com.example.hotel.controller;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.hotel.entity.Room;
import com.example.hotel.service.RoomService;

@RestController
@RequestMapping("/api/rooms")

public class RoomController {
	  
	  private final RoomService service;

	    public RoomController(RoomService service) {
	        this.service = service;
	    }

	    @PostMapping
	    public Room addRoom(@RequestBody Room room) {
	        return service.addRoom(room);
	    }

	    @GetMapping("/available")
	    public List<Room> availableRooms() {
	        return service.getAvailableRooms();
	    }

	    @DeleteMapping("/{id}")
	    public void deleteRoom(@PathVariable Long id) {
	        service.deleteRoom(id);
	    }
	}


