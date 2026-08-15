package com.mysite.sbb.domain.board.category;

import com.mysite.sbb.domain.board.category.entity.PostCategory;
import com.mysite.sbb.domain.board.category.repository.PostCategoryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PostCategoryInitData {

    @Bean
    CommandLineRunner initPostCategory(PostCategoryRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new PostCategory("공지사항"));
                repository.save(new PostCategory("자유게시판"));
                repository.save(new PostCategory("질문게시판"));
            }
        };
    }
}
