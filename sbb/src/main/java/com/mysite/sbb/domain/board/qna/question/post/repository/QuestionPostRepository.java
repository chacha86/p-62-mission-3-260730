package com.mysite.sbb.domain.board.qna.question.post.repository;

import com.mysite.sbb.domain.board.qna.question.post.entity.QuestionPost;
import lombok.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuestionPostRepository extends JpaRepository<QuestionPost, Long> {
    @NonNull
    Page<QuestionPost> findAll(@NonNull Pageable pageable);
}
