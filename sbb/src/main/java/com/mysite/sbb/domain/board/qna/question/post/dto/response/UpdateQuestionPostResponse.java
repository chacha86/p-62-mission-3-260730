package com.mysite.sbb.domain.board.qna.question.post.dto.response;

import com.mysite.sbb.domain.board.qna.question.post.entity.QuestionPost;

import java.time.LocalDateTime;

public record UpdateQuestionPostResponse(
        Long id,
        String title,
        String content,
        LocalDateTime modifiedDate
) {
    public static UpdateQuestionPostResponse from(QuestionPost post) {
        return new UpdateQuestionPostResponse(
                post.getId(),
                post.getTitle(),
                post.getContent(),
                post.getModifiedDate());
    }
}
