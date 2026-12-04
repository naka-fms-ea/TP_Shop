package fr.fms.TP_Shop.dao;

import fr.fms.TP_Shop.entities.Article;
import fr.fms.TP_Shop.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    //@Query("select C from Category C")
    //public List<Category> searchCategories();

    public Category searchCategoryById(Long id);

    public Category getCategoryById(long id);

    List<Category> id(long id);
}
