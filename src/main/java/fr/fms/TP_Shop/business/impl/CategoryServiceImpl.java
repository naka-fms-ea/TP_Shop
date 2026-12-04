package fr.fms.TP_Shop.business.impl;

import fr.fms.TP_Shop.entities.Article;
import fr.fms.TP_Shop.entities.Category;
import fr.fms.TP_Shop.dao.ArticleRepository;
import fr.fms.TP_Shop.dao.CategoryRepository;
import fr.fms.TP_Shop.business.CategoryService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CategoryServiceImpl implements CategoryService {

    private final ArticleRepository articleRepository;
    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
        this.articleRepository = articleRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Category createCategory(String name, String description) {
        Category category = new Category(name.trim(), description);
        return categoryRepository.save(category);
    }

    @Override
    public void deleteCategory(Long id) {
        Category category = categoryRepository.getCategoryById(id);
        categoryRepository.delete(category);
    }

    @Override
    public Category updateCategory(Long id, String name, String description) {

        Category category = categoryRepository.getCategoryById(id);

        category.setName(name.trim());
        category.setDescription(description);

        return categoryRepository.save(category);

    }

    @Override
    public Category getCategoryById(Long id) {
        return categoryRepository.getCategoryById(id);
    }

}
