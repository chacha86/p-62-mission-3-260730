package com.mysite.sbb.domain.board.qna.question.post.dto.response;

import com.mysite.sbb.domain.board.qna.question.post.entity.QuestionPost;
import com.mysite.sbb.global.dto.AuthorInfo;
import lombok.AccessLevel;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder(access = AccessLevel.PRIVATE)
public record GetQuestionPostResponse(
        Long id,
        String title,
        String content,
        Integer viewCount,
        Long voteCount,
        AuthorInfo author,
        Long categoryId,
        String categoryName,
        LocalDateTime createdDate,
        LocalDateTime modifiedDate
) {
    public static GetQuestionPostResponse from(QuestionPost post, Long voteCount) {
        return GetQuestionPostResponse.builder()
                .id(post.getId())
                .title(post.getTitle())
                .content(post.getContent())
                .viewCount(post.getViewCount())
                .voteCount(voteCount)
                .author(AuthorInfo.from(post.getAuthor()))
                .categoryId(post.getCategory().getId())
                .categoryName(post.getCategory().getName())
                .createdDate(post.getCreatedDate())
                .modifiedDate(post.getModifiedDate())
                .build();
    }
}

