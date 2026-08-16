package com.mysite.sbb.domain.board.qna.answer.post.dto.response;

import com.mysite.sbb.domain.board.qna.answer.post.entity.AnswerPost;
import com.mysite.sbb.global.dto.AuthorInfo;
import lombok.AccessLevel;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder(access = AccessLevel.PRIVATE)
public record GetAnswerPostResponse(
        Long id,
        String content,
        AuthorInfo author,
        Long questionId,
        Long voteCount,
        LocalDateTime createdDate,
        LocalDateTime modifiedDate
) {
    public static GetAnswerPostResponse from(AnswerPost post, Long voteCount) {
        return GetAnswerPostResponse.builder()
                .id(post.getId())
                .content(post.getContent())
                .author(AuthorInfo.from(post.getAuthor()))
                .questionId(post.getQuestionPost().getId())
                .voteCount(voteCount)
                .createdDate(post.getCreatedDate())
                .modifiedDate(post.getModifiedDate())
                .build();
    }
}

