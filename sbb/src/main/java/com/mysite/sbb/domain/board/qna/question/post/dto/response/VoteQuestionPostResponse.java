package com.mysite.sbb.domain.board.qna.question.post.dto.response;

import com.mysite.sbb.domain.board.qna.question.post.entity.QuestionPostVote;
import lombok.AccessLevel;
import lombok.Builder;

@Builder(access = AccessLevel.PRIVATE)
public record VoteQuestionPostResponse(
        Long voteId,
        Long questionPostId,
        Long authorId
) {
    public static VoteQuestionPostResponse from(QuestionPostVote vote) {
        return VoteQuestionPostResponse.builder()
                .voteId(vote.getId())
                .questionPostId(vote.getQuestionPost().getId())
                .authorId(vote.getAuthor().getId())
                .build();
    }
}
