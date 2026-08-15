package com.mysite.sbb.domain.board.qna.question.reply.repository;

import com.mysite.sbb.domain.board.qna.question.reply.entity.QuestionReply;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuestionReplyRepository extends JpaRepository<QuestionReply, Long> {
    Page<QuestionReply> findAllByQuestionPostId(Long questionPostId, Pageable pageable);
}
