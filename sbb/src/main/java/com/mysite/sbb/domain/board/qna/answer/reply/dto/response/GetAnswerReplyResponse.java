package com.mysite.sbb.domain.board.qna.answer.reply.dto.response;

import com.mysite.sbb.domain.board.qna.answer.reply.entity.AnswerReply;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;

@Builder
public record GetAnswerReplyResponse(
        Long id,
        String content,
        Long parentId,
        List<Long> childIds,
        LocalDateTime createdDate,
        LocalDateTime modifiedDate
) {
    public static GetAnswerReplyResponse from(AnswerReply reply) {
        return GetAnswerReplyResponse.builder()
                .id(reply.getId())
                .content(reply.getContent())
                .parentId(reply.getParent() != null ?
                        reply.getParent().getId() :
                        null)
                .childIds(reply.getChildren().stream()
                        .map(AnswerReply::getId)
                        .toList())
                .createdDate(reply.getCreatedDate())
                .modifiedDate(reply.getModifiedDate())
                .build();
    }
}
