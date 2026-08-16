package com.mysite.sbb.domain.board.qna.answer.reply.dto.response;

import com.mysite.sbb.domain.board.qna.answer.reply.entity.AnswerReply;

import java.time.LocalDateTime;

public record ShallowDeleteAnswerReplyResponse(
        Long id,
        String content,
        Long authorId,
        boolean deleted,
        LocalDateTime deletedDate
) {
    public static ShallowDeleteAnswerReplyResponse from(AnswerReply reply) {
        return new ShallowDeleteAnswerReplyResponse(
                reply.getId(),
                reply.getContent(),
                reply.getAuthor().getId(),
                reply.isDeleted(),
                reply.getModifiedDate()
        );
    }
}
