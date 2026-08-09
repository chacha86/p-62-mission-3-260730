package com.mysite.sbb.domain.question.reply.repository;

import com.mysite.sbb.domain.question.reply.entity.QuestionReply;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuestionReplyRepository extends JpaRepository<QuestionReply, Integer> {
}
