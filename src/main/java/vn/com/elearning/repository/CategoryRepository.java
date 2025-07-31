package vn.com.elearning.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import vn.com.elearning.entity.Category;

import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {

    @Query("FROM Category s WHERE s.categoryName LIKE CONCAT('%', :categoryName, '%')")
    List<Category> searchByCategoryName(@Param("categoryName") String categoryName);

    boolean existsByCategoryName(String categoryName);
}
