package com.mysite.sbb.domain.board.qna.question.post.dto.request;

import com.mysite.sbb.domain.board.qna.question.post.entity.QuestionPost;
import lombok.AccessLevel;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder(access = AccessLevel.PRIVATE)
public record UpdateQuestionPostViewCountResponse(
        Long id,
        String title,
        Long authorId,
        Integer viewCount,
        LocalDateTime modifiedDate
) {
    public static UpdateQuestionPostViewCountResponse from(QuestionPost post) {
        return UpdateQuestionPostViewCountResponse.builder()
                .id(post.getId())
                .title(post.getTitle())
                .authorId(post.getAuthor().getId())
                .viewCount(post.getViewCount())
                .modifiedDate(post.getModifiedDate())
                .build();
    }
}
