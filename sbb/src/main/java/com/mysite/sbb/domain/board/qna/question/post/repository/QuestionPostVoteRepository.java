package com.mysite.sbb.domain.board.qna.question.post.repository;

import com.mysite.sbb.domain.board.qna.question.post.entity.QuestionPostVote;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionPostVoteRepository extends JpaRepository<QuestionPostVote, Long> {
    long countByQuestionPostId(Long questionPostId);
    boolean existsByQuestionPostIdAndAuthorId(Long questionPostId, Long authorId);
    void deleteByQuestionPostIdAndAuthorId(Long questionPostId, Long authorId);
}
