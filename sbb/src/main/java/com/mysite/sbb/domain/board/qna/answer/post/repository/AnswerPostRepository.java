package com.mysite.sbb.domain.board.qna.answer.post.repository;

import com.mysite.sbb.domain.board.qna.answer.post.entity.AnswerPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AnswerPostRepository extends JpaRepository<AnswerPost, Long> {
    List<AnswerPost> findAllByQuestionPost_IdOrderByCreatedDate(Long questionPostId);
}
