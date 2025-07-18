package vn.com.elearning.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import vn.com.elearning.dto.StudentDTO;
import vn.com.elearning.entity.Student;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
    @Query("SELECT s FROM Student s WHERE s.fullName = :fullName")
    List<Student> findByName (String fullName);

    @Query("SELECT s FROM Student s WHERE s.username = :username")
    Optional<Student> findByUsername(String username);

    Optional<Student> findByEmail(String email);
}
