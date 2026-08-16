package com.mysite.sbb.domain.board.qna.question.reply.dto.response;

import com.mysite.sbb.domain.board.qna.question.reply.entity.QuestionReply;

import java.time.LocalDateTime;

public record ShallowDeleteQuestionReplyResponse(
        Long id,
        String content,
        Long authorId,
        boolean deleted,
        LocalDateTime deletedDate
) {
    public static ShallowDeleteQuestionReplyResponse from(QuestionReply reply) {
        return new ShallowDeleteQuestionReplyResponse(
                reply.getId(),
                reply.getContent(),
                reply.getAuthor().getId(),
                reply.isDeleted(),
                reply.getModifiedDate()
        );
    }
}
