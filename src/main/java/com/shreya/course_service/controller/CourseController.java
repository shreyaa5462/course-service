package com.shreya.course_service.controller;
import org.springframework.web.bind.annotation.*;
import com.shreya.course_service.service.CourseService;
import com.shreya.course_service.entity.Course;
import java.util.*;
@RestController

@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(
            CourseService courseService) {

        this.courseService = courseService;
    }

    @PostMapping
    public Course createCourse(
            @RequestBody Course course) {

        return courseService.createCourse(course);
    }

    @GetMapping
    public List<Course> getAllCourses() {

        return courseService.getAllCourses();
    }

    @GetMapping("/{id}")
    public Course getCourseById(
            @PathVariable Long id) {

        return courseService.getCourseById(id);
    }
}