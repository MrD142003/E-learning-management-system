package vn.com.elearning.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import vn.com.elearning.entity.Student;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

    @Query("FROM Student s WHERE s.fullName LIKE CONCAT('%', :fullName, '%')")
    Page<Student> findByFullName(@Param("fullName") String fullName, Pageable pageable);

    boolean existsByUsername(String username);

    boolean existsByUsernameAndIdNot(String username, int id);

    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(String email, int id);
}
