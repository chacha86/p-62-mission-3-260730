package com.mysite.sbb.domain.board.qna.answer.post.repository;

import com.mysite.sbb.domain.board.qna.answer.post.entity.AnswerPostVote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AnswerPostVoteRepository extends JpaRepository<AnswerPostVote, Long> {
    long countByAnswerPostId(Long answerPostId);
    boolean existsByAnswerPostIdAndAuthorId(Long answerPostId, Long authorId);
    void deleteByAnswerPostIdAndAuthorId(Long answerPostId, Long authorId);
}
