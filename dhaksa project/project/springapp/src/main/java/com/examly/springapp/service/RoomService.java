package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Room;

public interface RoomService {

    Room save(Room room);

    List<Room> findAll();

    Room findById(Long id);

    Room update(Long id, Room room);

    
    List<Room> findByRoomNumber(String roomNumber);

    List<Room> findByCategoryName(String categoryName);
}
