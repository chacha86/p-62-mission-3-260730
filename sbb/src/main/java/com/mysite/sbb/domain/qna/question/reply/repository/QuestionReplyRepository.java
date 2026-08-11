package com.mysite.sbb.domain.qna.question.reply.repository;

import com.mysite.sbb.domain.qna.question.reply.entity.QuestionReply;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuestionReplyRepository extends JpaRepository<QuestionReply, Integer> {
}
