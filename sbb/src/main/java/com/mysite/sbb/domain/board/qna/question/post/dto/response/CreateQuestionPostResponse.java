package com.mysite.sbb.domain.board.qna.question.post.dto.response;

import com.mysite.sbb.domain.board.qna.question.post.entity.QuestionPost;

import java.time.LocalDateTime;

public record CreateQuestionPostResponse(
        Long id,
        String title,
        String content,
        Long authorId,
        LocalDateTime createdDate,
        LocalDateTime modifiedDate
) {
    public static CreateQuestionPostResponse from(QuestionPost post) {
        return new CreateQuestionPostResponse(
                post.getId(),
                post.getTitle(),
                post.getContent(),
                post.getAuthorId(),
                post.getCreatedDate(),
                post.getModifiedDate()
        );
    }
}
