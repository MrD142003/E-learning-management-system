package vn.com.elearning.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import vn.com.elearning.entity.Course;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourseRepository extends JpaRepository<Course, Integer> {
    @Query(value = "From Course WHERE name = :name")
    Optional<Course> getCoursesByName(String name);

    @Query("FROM Course c WHERE c.name LIKE %:name%")
    List<Course> findCourseByName(@Param("name") String name);

    @Query(value = "From Course c WHERE c.category.id = :idCategory")
    List<Course> getCoursesByCategoryId(@Param("idCategory") int categoryId);
}
