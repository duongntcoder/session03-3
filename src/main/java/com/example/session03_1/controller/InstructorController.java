package com.example.session03_1.controller;

import com.example.session03_1.model.Instructor;
import com.example.session03_1.response.ApiResponse;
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

    @GetMapping
    public ResponseEntity<ApiResponse<List<Instructor>>> getAllInstructors() {

        List<Instructor> instructors = instructorService.getAllInstructors();

        ApiResponse<List<Instructor>> response =
                new ApiResponse<>(true, "Get all instructors successfully", instructors);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> getInstructorById(@PathVariable int id) {

        Instructor instructor = instructorService.getInstructorById(id);

        if (instructor == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Instructor not found", null));
        }

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Instructor found", instructor)
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Instructor>> createInstructor(@RequestBody Instructor instructor) {

        Instructor created = instructorService.createInstructor(instructor);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(true, "Instructor created successfully", created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> updateInstructor(
            @PathVariable int id,
            @RequestBody Instructor instructor) {

        Instructor updated = instructorService.updateInstructor(id, instructor);

        if (updated == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Instructor not found", null));
        }

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Instructor updated successfully", updated)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> deleteInstructor(@PathVariable int id) {

        Instructor deleted = instructorService.deleteInstructorById(id);

        if (deleted == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Instructor not found", null));
        }

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Instructor deleted successfully", deleted)
        );
    }
}