package vn.com.elearning.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import vn.com.elearning.dto.StudentDTO;
import vn.com.elearning.entity.Student;
import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
    @Query("FROM Student WHERE fullName= :fullName")
    List<Student> getByFullName(String fullName);

    @Query("FROM Student s WHERE LOWER(s.fullName) LIKE LOWER(CONCAT(:fullName, '%'))")
    List<Student> findByFullName(@Param("fullName") String fullName);

    List<Student> findByFullNameStartingWithIgnoreCase(String fullName);

    Optional<Student> findByUsername(String username);

    Optional<Student> findByEmail(String email);

}
