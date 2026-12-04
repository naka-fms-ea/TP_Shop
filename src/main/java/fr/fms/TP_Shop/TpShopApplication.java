package fr.fms.TP_Shop;

import fr.fms.TP_Shop.dao.ArticleRepository;
import fr.fms.TP_Shop.dao.CategoryRepository;
import fr.fms.TP_Shop.entities.Article;
import fr.fms.TP_Shop.entities.Category;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TpShopApplication implements CommandLineRunner {

	private final ArticleRepository articleRepository;
	private final CategoryRepository categoryRepository;

	public TpShopApplication(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
		this.articleRepository = articleRepository;
		this.categoryRepository = categoryRepository;
	}

	public static void main(String[] args) {
		SpringApplication.run(TpShopApplication.class, args);
	}

	@Override
	public void run(String... args) {
		Category smartphone = categoryRepository.save(new Category("Smartphone", "Description"));
		Category tablet = categoryRepository.save(new Category("Tablette", "Description"));
		Category PC = categoryRepository.save(new Category("PC", "Description"));

		articleRepository.save(new Article("GalaxyS42", "Description", "Samsung", 1000, smartphone));
		articleRepository.save(new Article("iPhone 28,5 Perfect Pro Max Super", "Description", "Apple", 1000, smartphone));
		articleRepository.save(new Article("SpaceTab", "Description", "Samsung", 100, tablet));
		articleRepository.save(new Article("ePad", "Description", "Apple", 99.99, tablet));
		articleRepository.save(new Article("S9", "Description", "Samsung", 250, smartphone));
		articleRepository.save(new Article("S8", "Description", "Samsung", 250, smartphone));
		articleRepository.save(new Article("GalaxyTab", "Description", "Samsung", 350, tablet));
		articleRepository.save(new Article("R510", "Description", "Asus", 2000, PC));
		articleRepository.save(new Article("F2200X", "Description", "MSI", 1000, PC));

		//Afficher tous les articles en base
		for (Article article : articleRepository.findAll()) {
			System.out.println(article);
		}



	}

}
