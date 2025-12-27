package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.repository.RoomCategoryRepo;

@Service
public class RoomCategoryServiceImpl implements RoomCategoryService {

    private final RoomCategoryRepo repo;

    public RoomCategoryServiceImpl(RoomCategoryRepo repo) {
        this.repo = repo;
    }

    @Override
    public RoomCategory save(RoomCategory category) {
        return repo.save(category);
    }

    @Override
    public List<RoomCategory> findAll() {
        return repo.findAll();
    }

    @Override
    public RoomCategory findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public RoomCategory update(Long id, RoomCategory category) {
        RoomCategory existing = repo.findById(id).orElse(null);
        if (existing == null) return null;
        existing.setCategoryName(category.getCategoryName());
        return repo.save(existing);
    }

    
    @Override
    public Page<RoomCategory> findPaginated(int page, int size) {
        return repo.findAll(PageRequest.of(page, size));
    }
}
