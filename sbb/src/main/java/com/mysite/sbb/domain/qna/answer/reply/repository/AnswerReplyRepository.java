package com.mysite.sbb.domain.qna.answer.reply.repository;

import com.mysite.sbb.domain.qna.answer.reply.entity.AnswerReply;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AnswerReplyRepository extends JpaRepository<AnswerReply, Integer> {
}
