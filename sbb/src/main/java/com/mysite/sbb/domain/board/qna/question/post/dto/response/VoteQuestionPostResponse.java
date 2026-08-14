package com.mysite.sbb.domain.board.qna.question.post.dto.response;

import com.mysite.sbb.domain.board.qna.question.post.entity.QuestionPostVote;

public record VoteQuestionPostResponse(
        Long voteId,
        Long questionPostId,
        Long authorId
) {
    public static VoteQuestionPostResponse from(QuestionPostVote vote) {
        return new VoteQuestionPostResponse(
                vote.getId(),
                vote.getQuestionPost().getId(),
                vote.getAuthor().getId());
    }
}
