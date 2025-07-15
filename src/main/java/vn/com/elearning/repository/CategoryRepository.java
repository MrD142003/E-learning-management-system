package vn.com.elearning.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import vn.com.elearning.entity.Category;

import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {
    @Query("FROM Category WHERE category= :category")
    List<Category> getCategoryBy(String category);

    @Query("FROM Category WHERE detailCategory= :detailCategory")
    List<Category> getDetailCategoryBy(String detailCategory);
}
