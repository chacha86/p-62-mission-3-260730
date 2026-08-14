package com.mysite.sbb.domain.board.qna.answer.reply.dto.response;

import com.mysite.sbb.domain.board.qna.answer.reply.entity.AnswerReply;

import java.time.LocalDateTime;

public record CreateChildAnswerReplyResponse(
        Long id,
        String content,
        Long authorId,
        Long parentId,
        LocalDateTime createdDate
) {
    public static CreateChildAnswerReplyResponse from(AnswerReply reply) {
        return new CreateChildAnswerReplyResponse(
                reply.getId(),
                reply.getContent(),
                reply.getAuthor().getId(),
                reply.getParent().getId(),
                reply.getCreatedDate()
        );
    }
}
