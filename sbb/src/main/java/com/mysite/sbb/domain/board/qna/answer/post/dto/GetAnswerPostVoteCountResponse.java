package com.mysite.sbb.domain.board.qna.answer.post.dto;

public record GetAnswerPostVoteCountResponse(
        Long answerPostId,
        Long authorId,
        Long voteCount
) {
    public static GetAnswerPostVoteCountResponse of(
            Long answerPostId,
            Long authorId,
            Long voteCount
    ) {
        return new GetAnswerPostVoteCountResponse(
                answerPostId,
                authorId,
                voteCount);
    }
}
