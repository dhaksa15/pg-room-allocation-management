package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Guest;

public interface GuestService {

    Guest save(Guest guest);

    List<Guest> findAll();

    Guest findById(Long id);

    Guest update(Long id, Guest guest);

    List<Guest> findByPhone(String phone);

    List<Guest> findByEmail(String email);
}
