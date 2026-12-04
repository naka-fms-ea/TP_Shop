package fr.fms.TP_Shop.business.impl;

import fr.fms.TP_Shop.entities.Article;
import fr.fms.TP_Shop.entities.Category;
import fr.fms.TP_Shop.dao.ArticleRepository;
import fr.fms.TP_Shop.dao.CategoryRepository;
import fr.fms.TP_Shop.business.ArticleService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
@Transactional
public class ArticleServiceImpl implements ArticleService {

    private final ArticleRepository articleRepository;
    private final CategoryRepository categoryRepository;

    public ArticleServiceImpl(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
        this.articleRepository = articleRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Article> getAllArticles() {
        return articleRepository.findAll();
    }

    @Override
    public Article createArticle(String name, String description, String brand, double price, Long categoryId) {
        Category category = categoryRepository.searchCategoryById(categoryId);
        Article article = new Article(name.trim(), description, brand, price, category);
        return articleRepository.save(article);
    }

    @Override
    public void deleteArticle(Long id) {

        Article article = articleRepository.getArticleById(id);

        articleRepository.delete(article);

    }

    @Override
    public Article updateArticle(Long id, String name, String description, String brand, double price, Long categoryId) {

        Article article = articleRepository.getArticleById(id);

        Category category = categoryRepository.searchCategoryById(categoryId);

        article.setName(name.trim());
        article.setDescription(description);
        article.setBrand(brand);
        article.setPrice(price);
        article.setCategory(category);

        return articleRepository.save(article);

    }

    @Override
    public Article getArticleById(Long id) {
        return articleRepository.getArticleById(id);
    }

    @Override
    public List<Article> getArticlesByCategory(Long categoryId) {
        return articleRepository.getArticlesByCategory_Id(categoryId);
    }

}
