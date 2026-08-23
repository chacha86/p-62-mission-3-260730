package com.mysite.sbb;

import com.mysite.sbb.category.entity.Category;
import com.mysite.sbb.category.repository.CategoryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SbbApplication {


	public static void main(String[] args) {

		SpringApplication.run(SbbApplication.class, args);
	}

	// SbbApplication.java에 Bean 추가
	@Bean
    CommandLineRunner initCategories(CategoryRepository categoryRepository) {
		return args -> {
			if (categoryRepository.count() == 0) {
				Category qna = new Category();
				qna.setName("qna");
				qna.setTitle("질문답변");
				categoryRepository.save(qna);

				Category free = new Category();
				free.setName("free");
				free.setTitle("자유게시판");
				categoryRepository.save(free);

				Category lecture = new Category();
				lecture.setName("lecture");
				lecture.setTitle("강좌");
				categoryRepository.save(lecture);
			}
		};
	}




}
