package com.shreya.course_service.service;
import org.springframework.stereotype.Service;
import com.shreya.course_service.repository.CourseRepository;
import com.shreya.course_service.entity.Course;
import java.util.*;
@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(
            CourseRepository courseRepository) {

        this.courseRepository = courseRepository;
    }

    public Course createCourse(Course course) {

        return courseRepository.save(course);
    }

    public List<Course> getAllCourses() {

        return courseRepository.findAll();
    }

    public Course getCourseById(Long id) {

        return courseRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Course not found"
                        ));
    }
}