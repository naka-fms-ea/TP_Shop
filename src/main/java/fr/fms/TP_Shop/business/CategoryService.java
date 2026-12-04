package fr.fms.TP_Shop.business;

import fr.fms.TP_Shop.entities.Category;

import java.util.List;

public interface CategoryService {

    public Category createCategory(String name, String description);

    public void deleteCategory(Long id);

    public Category updateCategory(Long id, String name, String description);

    public Category getCategoryById(Long id);

}
