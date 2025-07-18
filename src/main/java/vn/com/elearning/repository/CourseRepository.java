package vn.com.elearning.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.com.elearning.entity.Courses;

import java.util.Optional;

@Repository
public interface CourseRepository extends JpaRepository<Courses, Integer> {
    Optional<Courses> findCourseById(int id);
}
