package com.example.session03_1.controller;

import com.example.session03_1.model.Instructor;
import com.example.session03_1.service.InstructorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/instructors")
public class InstructorController {

    private final InstructorService instructorService;

    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    // Lấy danh sách
    @GetMapping
    public ResponseEntity<List<Instructor>> getAllInstructors() {
        return ResponseEntity.ok(instructorService.getAllInstructors());
    }

    // Lấy theo id
    @GetMapping("/{id}")
    public ResponseEntity<Instructor> getInstructorById(@PathVariable int id) {

        Instructor instructor = instructorService.getInstructorById(id);

        if (instructor == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(instructor);
    }

    // Thêm mới
    @PostMapping
    public ResponseEntity<Instructor> createInstructor(
            @RequestBody Instructor instructor) {

        Instructor created = instructorService.createInstructor(instructor);

        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // Cập nhật
    @PutMapping("/{id}")
    public ResponseEntity<Instructor> updateInstructor(
            @PathVariable int id,
            @RequestBody Instructor instructor) {

        Instructor updated =
                instructorService.updateInstructor(id, instructor);

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updated);
    }

    // Xóa
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInstructor(@PathVariable int id) {

        Instructor deleted =
                instructorService.deleteInstructorById(id);

        if (deleted == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}