package com.mysite.sbb.domain.board.qna.answer.post.dto.response;

import com.mysite.sbb.domain.board.qna.answer.post.entity.AnswerPost;

import java.time.LocalDateTime;

public record GetAnswerPostResponse(
        Long id,
        String content,
        Long authorId,
        Long questionId,
        LocalDateTime createdDate,
        LocalDateTime modifiedDate
) {
    public static GetAnswerPostResponse from(AnswerPost post) {
        return new GetAnswerPostResponse(
                post.getId(),
                post.getContent(),
                post.getAuthor().getId(),
                post.getQuestionPost().getId(),
                post.getCreatedDate(),
                post.getModifiedDate()
        );
    }
}
