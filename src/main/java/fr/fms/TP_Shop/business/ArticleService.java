package fr.fms.TP_Shop.business;

import fr.fms.TP_Shop.entities.Article;

import java.util.List;

public interface ArticleService {

    public List<Article> getAllArticles();

    public Article createArticle(String name, String description, String brand, double price, Long categoryId);

    public void deleteArticle(Long id);

    public Article updateArticle(Long id, String name, String description, String brand, double price, Long categoryId);

    public Article getArticleById(Long id);

    public List<Article> getArticlesByCategory(Long categoryId);

}
