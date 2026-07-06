package com.example.session03_1.repository;

import com.example.session03_1.model.Course;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CourseRepository {

    private final List<Course> courses = new ArrayList<>();

    public CourseRepository() {
        courses.add(new Course(1, "Java Spring Boot", "OPEN", 1));
        courses.add(new Course(2, "Database Design", "OPEN", 2));
    }

    public List<Course> findAll() {
        return courses;
    }

    public Course findById(int id) {
        for (Course course : courses) {
            if (course.getId() == id) {
                return course;
            }
        }
        return null;
    }

    public Course create(Course course) {
        courses.add(course);
        return course;
    }

    public Course update(int id, Course newCourse) {

        Course course = findById(id);

        if (course == null) {
            return null;
        }

        course.setTitle(newCourse.getTitle());
        course.setStatus(newCourse.getStatus());
        course.setInstructorId(newCourse.getInstructorId());

        return course;
    }

    public Course deleteById(int id) {

        Course course = findById(id);

        if (course != null) {
            courses.remove(course);
        }

        return course;
    }
}