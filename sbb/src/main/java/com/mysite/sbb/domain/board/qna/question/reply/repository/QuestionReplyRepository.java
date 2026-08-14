package com.mysite.sbb.domain.board.qna.question.reply.repository;

import com.mysite.sbb.domain.board.qna.question.reply.entity.QuestionReply;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionReplyRepository extends JpaRepository<QuestionReply, Long> {
    List<QuestionReply> findAllByQuestionPostId(Long questionPostId);
}
