package com.mysite.sbb.domain.board.qna.answer.post.repository;

import com.mysite.sbb.domain.board.qna.answer.post.entity.AnswerPost;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AnswerPostRepository extends JpaRepository<AnswerPost, Long> {
    Page<AnswerPost> findAllByQuestionPost_Id(Long questionPostId, Pageable pageable);
}
