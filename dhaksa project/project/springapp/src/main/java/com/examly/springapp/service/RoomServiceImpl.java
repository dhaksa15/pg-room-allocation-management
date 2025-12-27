package com.examly.springapp.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Room;
import com.examly.springapp.repository.RoomRepo;

@Service
public class RoomServiceImpl implements RoomService {

    private final RoomRepo repo;

    public RoomServiceImpl(RoomRepo repo) {
        this.repo = repo;
    }

    public Room save(Room room) {
        return repo.save(room);
    }

    public List<Room> findAll() {
        return repo.findAll();
    }

    public Room findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Room update(Long id, Room room) {
        Room existing = repo.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setRoomNumber(room.getRoomNumber());
        existing.setPricePerNight(room.getPricePerNight());
        existing.setAvailable(room.isAvailable());
        existing.setRoomCategory(room.getRoomCategory());

        return repo.save(existing);
    }

    public List<Room> findByRoomNumber(String number) {
        return repo.findByRoomNumber(number);
    }

    public List<Room> findByCategoryName(String name) {
        return repo.findByRoomCategory_CategoryName(name);
    }
}
