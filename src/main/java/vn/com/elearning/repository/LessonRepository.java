package vn.com.elearning.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.com.elearning.entity.Lessons;

@Repository
public interface LessonRepository extends JpaRepository<Lessons, Integer> {
}
