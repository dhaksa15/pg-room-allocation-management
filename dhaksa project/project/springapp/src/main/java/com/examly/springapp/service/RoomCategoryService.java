package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.examly.springapp.model.RoomCategory;

public interface RoomCategoryService {

    RoomCategory save(RoomCategory category);

    List<RoomCategory> findAll();

    RoomCategory findById(Long id);

    RoomCategory update(Long id, RoomCategory category);

    Page<RoomCategory> findPaginated(int page, int size);
}
