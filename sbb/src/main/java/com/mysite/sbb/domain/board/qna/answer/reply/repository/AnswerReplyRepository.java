package com.mysite.sbb.domain.board.qna.answer.reply.repository;

import com.mysite.sbb.domain.board.qna.answer.reply.entity.AnswerReply;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AnswerReplyRepository extends JpaRepository<AnswerReply, Long> {
    List<AnswerReply> findAllByAnswerPostId(Long postId);
}
