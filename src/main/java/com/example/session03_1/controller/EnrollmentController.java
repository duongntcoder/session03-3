package com.example.session03_1.controller;

import com.example.session03_1.model.Enrollment;
import com.example.session03_1.response.ApiResponse;
import com.example.session03_1.service.EnrollmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Enrollment>>> getAllEnrollments() {

        List<Enrollment> enrollments = enrollmentService.getAllEnrollments();

        ApiResponse<List<Enrollment>> response =
                new ApiResponse<>(true, "Get all enrollments successfully", enrollments);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Enrollment>> getEnrollmentById(@PathVariable int id) {

        Enrollment enrollment = enrollmentService.getEnrollmentById(id);

        if (enrollment == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Enrollment not found", null));
        }

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Enrollment found", enrollment)
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Enrollment>> createEnrollment(@RequestBody Enrollment enrollment) {

        Enrollment created = enrollmentService.createEnrollment(enrollment);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(true, "Enrollment created successfully", created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Enrollment>> updateEnrollment(
            @PathVariable int id,
            @RequestBody Enrollment enrollment) {

        Enrollment updated = enrollmentService.updateEnrollment(id, enrollment);

        if (updated == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Enrollment not found", null));
        }

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Enrollment updated successfully", updated)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Enrollment>> deleteEnrollment(@PathVariable int id) {

        Enrollment deleted = enrollmentService.deleteEnrollmentById(id);

        if (deleted == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Enrollment not found", null));
        }

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Enrollment deleted successfully", deleted)
        );
    }
}