package fr.fms.TP_Shop.dao;

import fr.fms.TP_Shop.entities.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Long> {
    String name(String name);

    //@Query("select A from Article A")
    //public List<Article> searchArticles();

    public Article getArticleById(long id);

    public List<Article> getArticlesByCategory_Id(long id);

}
