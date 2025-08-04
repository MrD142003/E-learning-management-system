package vn.com.elearning.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import vn.com.elearning.entity.Lesson;

import java.util.List;
import java.util.Optional;

@Repository
public interface LessonRepository extends JpaRepository<Lesson, Integer> {
    @Query(value = "From Lesson WHERE lessonName = :lessonName")
    Optional<Lesson> getLessonByName(String lessonName);

    @Query("SELECT l FROM Lesson l WHERE l.course.id = :courseId AND l.isDeleted = false")
    List<Lesson> findByCourseId(int courseId);
}
