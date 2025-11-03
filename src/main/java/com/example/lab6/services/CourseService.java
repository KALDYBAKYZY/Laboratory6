package com.example.lab6.services;

import com.example.lab6.models.Course;
import com.example.lab6.repositories.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class CourseService {
    private final CourseRepository courseRepository;

    public List<Course> getCourses() {
        return courseRepository.findAll();
    }

    public Course addCourse(Course course) {
        return courseRepository.save(course);
    }

    public boolean deleteCourse(Long id) {
        Course c = courseRepository.findById(id).orElse(null);
        if (Objects.isNull(c)) {
            return false;
        }
        courseRepository.deleteById(id);
        return true;
    }
}
