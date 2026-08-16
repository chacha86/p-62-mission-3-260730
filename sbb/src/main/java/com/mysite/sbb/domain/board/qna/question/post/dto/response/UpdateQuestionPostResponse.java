package com.mysite.sbb.domain.board.qna.question.post.dto.response;

import com.mysite.sbb.domain.board.category.entity.PostCategory;
import com.mysite.sbb.domain.board.qna.question.post.entity.QuestionPost;
import lombok.AccessLevel;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder(access = AccessLevel.PRIVATE)
public record UpdateQuestionPostResponse(
        Long id,
        String title,
        String content,
        PostCategory category,
        LocalDateTime modifiedDate
) {
    public static UpdateQuestionPostResponse from(QuestionPost post) {
        return UpdateQuestionPostResponse.builder()
                .id(post.getId())
                .title(post.getTitle())
                .content(post.getContent())
                .category(post.getCategory())
                .modifiedDate(post.getModifiedDate())
                .build();
    }
}
