package com.mysite.sbb.domain.board.qna.answer.reply.dto.response;

import com.mysite.sbb.domain.board.qna.answer.reply.entity.AnswerReply;

public record UpdateAnswerReplyResponse(
        Long id,
        String content,
        Long authorId
) {
    public static UpdateAnswerReplyResponse from(AnswerReply reply) {
        return new UpdateAnswerReplyResponse(
                reply.getId(),
                reply.getContent(),
                reply.getAuthor().getId()
        );
    }
}
