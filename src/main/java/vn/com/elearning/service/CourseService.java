package vn.com.elearning.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vn.com.elearning.entity.Courses;
import vn.com.elearning.repository.CourseRepository;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {
    @Autowired
    private CourseRepository courseRepo;

    public List<Courses> getAllCourses() {
        return courseRepo.findAll();
    }

    public Optional<Courses> getCourseById(int courseId) {
        return courseRepo.findById(courseId);
    }
}
