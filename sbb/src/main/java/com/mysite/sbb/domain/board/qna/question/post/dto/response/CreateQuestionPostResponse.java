package com.mysite.sbb.domain.board.qna.question.post.dto.response;

import com.mysite.sbb.domain.board.qna.question.post.entity.QuestionPost;
import lombok.AccessLevel;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder(access = AccessLevel.PRIVATE)
public record CreateQuestionPostResponse(
        Long id,
        String title,
        String content,
        Long authorId,
        Long categoryId,
        LocalDateTime createdDate,
        LocalDateTime modifiedDate
) {
    public static CreateQuestionPostResponse from(QuestionPost post) {
        return CreateQuestionPostResponse.builder()
                .id(post.getId())
                .title(post.getTitle())
                .content(post.getContent())
                .authorId(post.getAuthor().getId())
                .categoryId(post.getCategory().getId())
                .createdDate(post.getCreatedDate())
                .modifiedDate(post.getModifiedDate())
                .build();
    }
}
