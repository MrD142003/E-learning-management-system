package vn.com.elearning.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.com.elearning.entity.Subject;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


@Repository
public interface SubjectRepository extends JpaRepository<Subject, Integer> {

    @Query("FROM Subject s WHERE s.subjectName LIKE CONCAT('%', :subjectName, '%')")
    Page<Subject> findBySubjectName(@Param("subjectName") String subjectName, Pageable pageable);

    boolean existsBySubjectNameAndIdNot(String subjectName, Integer id);


}
