package com.mysite.sbb.domain.board.qna.question.reply.dto.response;

import com.mysite.sbb.domain.board.qna.question.reply.entity.QuestionReply;

import java.time.LocalDateTime;

public record CreateParentQuestionReplyResponse(
        Long id,
        String content,
        Long authorId,
        LocalDateTime createdDate
) {
    public static CreateParentQuestionReplyResponse from(QuestionReply reply) {
        return new CreateParentQuestionReplyResponse(
                reply.getId(),
                reply.getContent(),
                reply.getAuthor().getId(),
                reply.getCreatedDate()
        );
    }
}
