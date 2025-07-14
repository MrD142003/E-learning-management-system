package vn.com.elearning.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import vn.com.elearning.entity.Courses;
import vn.com.elearning.service.CourseService;

import java.util.List;

import java.util.Optional;

@RestController
@RequestMapping("/courses")
public class CourseController {
    @Autowired
    private CourseService courseService;

    @GetMapping
    public List<Courses> getAllCourses() {
        return courseService.getAllCourses();
    }


    @GetMapping("/{courseId}")
    public Courses getCourse(@PathVariable int courseId) {
        Optional<Courses> oplCourse = courseService.getCourseById(courseId);
        if (oplCourse.isEmpty()) {
            return null;
        }
        return oplCourse.get();
    }
}
