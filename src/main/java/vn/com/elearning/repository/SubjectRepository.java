package vn.com.elearning.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import vn.com.elearning.entity.Student;
import vn.com.elearning.entity.Subject;
import java.util.List;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, Integer> {
    @Query("FROM Subject WHERE subjectName= :subjectName")

    List<Subject> getBySubjectName(String subjectName);

    List<Subject> findBySubjectNameStartingWithIgnoreCase(String subjectName);

    @Query("FROM Subject s WHERE LOWER(s.subjectName) LIKE LOWER(CONCAT(:subjectName, '%'))")
    List<Student> findBySubjectName(@Param("subjectName") String subjectName);

}
