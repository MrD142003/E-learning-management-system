package vn.com.elearning.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.com.elearning.entity.Subject;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import vn.com.elearning.entity.Student;


@Repository
public interface SubjectRepository extends JpaRepository<Subject, Integer> {
    @Query("FROM Subject WHERE subjectName= :subjectName")

    List<Subject> getBySubjectName(String subjectName);

    List<Subject> findBySubjectNameStartingWithIgnoreCase(String subjectName);

    @Query("FROM Subject s WHERE LOWER(s.subjectName) LIKE LOWER(CONCAT(:subjectName, '%'))")
    List<Student> findBySubjectName(@Param("subjectName") String subjectName);

    public List<Subject> findAll();

    public Optional<Subject> findById(int id);

}
