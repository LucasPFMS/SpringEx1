package fr.fms.spring_shop_jpa;

import fr.fms.spring_shop_jpa.dao.ArticleRepository;
import fr.fms.spring_shop_jpa.dao.CategoryRepository;
import fr.fms.spring_shop_jpa.entities.Article;
import fr.fms.spring_shop_jpa.entities.Category;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringShopJpaApplication implements CommandLineRunner {

	private final ArticleRepository articleRepository;
	private final CategoryRepository categoryRepository;

	public SpringShopJpaApplication(ArticleRepository articleRepository,CategoryRepository categoryRepository){
		this.articleRepository = articleRepository;
		this.categoryRepository = categoryRepository;
	}

	public static void main(String[] args) {
		SpringApplication.run(SpringShopJpaApplication.class, args);
	}

	@Override
	public void run(String... args){
		articleRepository.save(new Article("S9","Samsung",250));
		articleRepository.save(new Article("S8","Samsung",250));
		articleRepository.save(new Article("Galaxy Tab","Samsung",350));

		for (Article article : articleRepository.findByBrandAndPriceGreaterThan("Samsung",300)){
			System.out.println(article);
		}
	}

}
