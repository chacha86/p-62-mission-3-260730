package com.mysite.sbb.domain.board.qna.question.reply.dto.response;

import com.mysite.sbb.domain.board.qna.question.reply.entity.QuestionReply;

public record UpdateQuestionReplyResponse(
        Long id,
        String content,
        Long authorId
) {
    public static UpdateQuestionReplyResponse from(QuestionReply reply) {
        return new UpdateQuestionReplyResponse(
                reply.getId(),
                reply.getContent(),
                reply.getAuthor().getId()
        );
    }
}
