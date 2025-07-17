package vn.com.elearning.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import vn.com.elearning.entity.ClassEntity;
import java.util.List;

@Repository
public interface ClassEntityRepository extends JpaRepository<ClassEntity, Integer> {
    @Query("FROM ClassEntity WHERE className= :className")
    List<ClassEntity> getByClassName(String className);
}
