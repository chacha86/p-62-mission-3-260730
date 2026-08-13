package com.mysite.sbb.domain.board.qna.question.post.dto;

import com.mysite.sbb.domain.board.qna.question.post.entity.QuestionPost;

import java.time.LocalDateTime;

public record GetQuestionPostResponse(
        Long id,
        String title,
        String content,
        String author,
        LocalDateTime createdDate,
        LocalDateTime modifiedDate
) {
    public static GetQuestionPostResponse from(QuestionPost post) {
        return new GetQuestionPostResponse(
                post.getId(),
                post.getTitle(),
                post.getContent(),
                post.getAuthor(),
                post.getCreatedDate(),
                post.getModifiedDate()
        );
    }
}
