package com.mysite.sbb.domain.board.qna.question.post.dto.response;

import lombok.AccessLevel;
import lombok.Builder;

@Builder(access = AccessLevel.PRIVATE)
public record GetQuestionPostVoteCountResponse(
        Long questionPostId,
        Long authorId,
        Long voteCount
) {
    public static GetQuestionPostVoteCountResponse of(
            Long questionPostId,
            Long authorId,
            Long voteCount
    ) {
        return GetQuestionPostVoteCountResponse.builder()
                .questionPostId(questionPostId)
                .authorId(authorId)
                .voteCount(voteCount)
                .build();
    }
}
