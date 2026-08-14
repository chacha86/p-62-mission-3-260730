package com.mysite.sbb.domain.board.qna.question.reply.dto.response;

import com.mysite.sbb.domain.board.qna.question.reply.entity.QuestionReply;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;

@Builder
public record GetQuestionReplyResponse(
        Long id,
        String content,
        Long parentId,
        List<Long> childIds,
        LocalDateTime createdDate,
        LocalDateTime modifiedDate
) {
    public static GetQuestionReplyResponse from(QuestionReply reply) {
        return GetQuestionReplyResponse.builder()
                .id(reply.getId())
                .content(reply.getContent())
                .parentId(reply.getParent() != null ?
                        reply.getParent().getId() :
                        null)
                .childIds(reply.getChildren().stream()
                        .map(QuestionReply::getId)
                        .toList())
                .createdDate(reply.getCreatedDate())
                .modifiedDate(reply.getModifiedDate())
                .build();
    }
}
