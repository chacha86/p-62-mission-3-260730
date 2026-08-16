package com.mysite.sbb.domain.board.qna.answer.post.dto.response;

import com.mysite.sbb.domain.board.qna.answer.post.entity.AnswerPost;

import java.time.LocalDateTime;

public record CreateAnswerPostResponse(
        Long id,
        String content,
        Long authorId,
        LocalDateTime createdDate,
        LocalDateTime modifiedDate
) {
    public static CreateAnswerPostResponse from(AnswerPost post) {
        return new CreateAnswerPostResponse(
                post.getId(),
                post.getContent(),
                post.getAuthor().getId(),
                post.getCreatedDate(),
                post.getModifiedDate()
        );
    }
}
