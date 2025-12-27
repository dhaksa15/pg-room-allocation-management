package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Guest;
import com.examly.springapp.repository.GuestRepo;

@Service
public class GuestServiceImpl implements GuestService {

    private final GuestRepo repo;

    public GuestServiceImpl(GuestRepo repo) {
        this.repo = repo;
    }

    @Override
    public Guest save(Guest guest) {
        return repo.save(guest);
    }

    @Override
    public List<Guest> findAll() {
        return repo.findAll();
    }

    @Override
    public Guest findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public Guest update(Long id, Guest guest) {
        Guest existing = repo.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setName(guest.getName());
        existing.setPhone(guest.getPhone());
        existing.setEmail(guest.getEmail());

        return repo.save(existing);
    }

    @Override
    public List<Guest> findByPhone(String phone) {
        return repo.findByPhone(phone);
    }

    @Override
    public List<Guest> findByEmail(String email) {
        return repo.findByEmail(email);
    }
}
