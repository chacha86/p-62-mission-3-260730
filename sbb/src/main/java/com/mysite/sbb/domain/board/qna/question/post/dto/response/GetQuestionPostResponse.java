package com.mysite.sbb.domain.board.qna.question.post.dto.response;

import com.mysite.sbb.domain.board.qna.question.post.entity.QuestionPost;
import lombok.AccessLevel;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder(access = AccessLevel.PRIVATE)
public record GetQuestionPostResponse(
        Long id,
        String title,
        String content,
        Integer viewCount,
        Long authorId,
        Long categoryId,
        LocalDateTime createdDate,
        LocalDateTime modifiedDate
) {
    public static GetQuestionPostResponse from(QuestionPost post) {
        return GetQuestionPostResponse.builder()
                .id(post.getId())
                .title(post.getTitle())
                .content(post.getContent())
                .viewCount(post.getViewCount())
                .authorId(post.getAuthor().getId())
                .categoryId(post.getCategory().getId())
                .createdDate(post.getCreatedDate())
                .modifiedDate(post.getModifiedDate())
                .build();
    }
}
