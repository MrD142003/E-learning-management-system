package vn.com.elearning.service;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import vn.com.elearning.entity.Course;
import vn.com.elearning.repository.CourseRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class CourseService {

    CourseRepository courseRepo;

    public List<Course> getAllCourses() {
        return courseRepo.findAll();
    }

    public Optional<Course> getCourseById(int courseId) {
        return courseRepo.findById(courseId);
    }

    public boolean save(Course course) {
        courseRepo.save(course);
        return true;
    }

    public List<Course> searchCourseByName(String name){
        List<Course> courses = courseRepo.findCourseByName(name);
        return courses;
    }

    public List<Course> searchCourseByCategoryId(int categoryId){
        List<Course> courses = courseRepo.getCoursesByCategoryId(categoryId);
        return courses;
    }

    public Optional<Course> getCourseByName(String name){
        Optional<Course> opCourse = courseRepo.getCoursesByName(name);
        return opCourse;
     }

    public boolean update(Course course){
        courseRepo.save(course);
        return true;
    }

    public boolean delete(Course course){
        courseRepo.delete(course);
        return true;
    }
}
