package com.mysite.sbb.domain.board.qna.question.reply.dto.response;

import com.mysite.sbb.domain.board.qna.question.reply.entity.QuestionReply;

import java.time.LocalDateTime;

public record CreateChildQuestionReplyResponse(
        Long id,
        String content,
        Long authorId,
        Long parentId,
        LocalDateTime createdDate
) {
    public static CreateChildQuestionReplyResponse from(QuestionReply reply) {
        return new CreateChildQuestionReplyResponse(
                reply.getId(),
                reply.getContent(),
                reply.getAuthor().getId(),
                reply.getParent().getId(),
                reply.getCreatedDate()
        );
    }
}
