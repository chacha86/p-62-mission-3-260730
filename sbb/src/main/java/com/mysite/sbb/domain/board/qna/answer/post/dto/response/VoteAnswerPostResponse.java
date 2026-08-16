package com.mysite.sbb.domain.board.qna.answer.post.dto.response;

import com.mysite.sbb.domain.board.qna.answer.post.entity.AnswerPostVote;

public record VoteAnswerPostResponse(
        Long voteId,
        Long answerPostId,
        Long authorId
) {
    public static VoteAnswerPostResponse from(AnswerPostVote vote) {
        return new VoteAnswerPostResponse(
                vote.getId(),
                vote.getAnswerPost().getId(),
                vote.getAuthor().getId());
    }
}
