package com.mysite.sbb.domain.board.qna.answer.reply.dto.response;

import com.mysite.sbb.domain.board.qna.answer.reply.entity.AnswerReply;

import java.time.LocalDateTime;

public record CreateParentAnswerReplyResponse(
        Long id,
        String content,
        Long authorId,
        LocalDateTime createdDate
) {
    public static CreateParentAnswerReplyResponse from(AnswerReply reply) {
        return new CreateParentAnswerReplyResponse(
                reply.getId(),
                reply.getContent(),
                reply.getAuthor().getId(),
                reply.getCreatedDate()
        );
    }
}
