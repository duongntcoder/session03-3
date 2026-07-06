package com.example.session03_1.controller;

import com.example.session03_1.model.Course;
import com.example.session03_1.response.ApiResponse;
import com.example.session03_1.service.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Course>>> getAllCourses() {

        List<Course> courses = courseService.getAllCourses();

        ApiResponse<List<Course>> response =
                new ApiResponse<>(true, "Get all courses successfully", courses);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> getCourseById(@PathVariable int id) {

        Course course = courseService.getCourseById(id);

        if (course == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Course not found", null));
        }

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Course found", course)
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Course>> createCourse(@RequestBody Course course) {

        Course created = courseService.createCourse(course);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(true, "Course created successfully", created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> updateCourse(
            @PathVariable int id,
            @RequestBody Course course) {

        Course updated = courseService.updateCourse(id, course);

        if (updated == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Course not found", null));
        }

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Course updated successfully", updated)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> deleteCourse(@PathVariable int id) {

        Course deleted = courseService.deleteCourseById(id);

        if (deleted == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Course not found", null));
        }

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Course deleted successfully", deleted)
        );
    }
}