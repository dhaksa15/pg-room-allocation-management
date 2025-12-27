package com.examly.springapp.controller;
import org.springframework.data.domain.Page;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.service.RoomCategoryService;

@RestController
@RequestMapping("/api/room-categories")
public class RoomCategoryController {

    private final RoomCategoryService service;

    public RoomCategoryController(RoomCategoryService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<RoomCategory> create(@RequestBody RoomCategory category) {
        RoomCategory saved = service.save(category);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<?> getAll() {
        List<RoomCategory> list = service.findAll();

        if (list == null || list.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {

        RoomCategory category = service.findById(id);

        if (category == null) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Room category not found");
        }

        return ResponseEntity.ok(category);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RoomCategory> update(
            @PathVariable Long id,
            @RequestBody RoomCategory category) {

        return ResponseEntity.ok(service.update(id, category));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<RoomCategory>> getPaginated(
        @PathVariable int page,
        @PathVariable int size) {

    Page<RoomCategory> result = service.findPaginated(page, size);
    return ResponseEntity.ok(result);
}

}
