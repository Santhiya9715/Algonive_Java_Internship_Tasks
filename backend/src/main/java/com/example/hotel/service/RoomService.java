package com.example.hotel.service;
import java.util.List;
import org.springframework.stereotype.Service;
import com.example.hotel.entity.Room;
import com.example.hotel.repository.RoomRepository;
@Service
public class RoomService {
	 private final RoomRepository repo;

	    public RoomService(RoomRepository repo) {
	        this.repo = repo;
	    }

	    public Room addRoom(Room room) {
	        return repo.save(room);
	    }

	    public List<Room> getAvailableRooms() {
	        return repo.findByAvailableTrue();
	    }

	    public void deleteRoom(Long id) {
	        repo.deleteById(id);
	    }
	}


