package com.mysite.sbb.domain.board.qna.question.post.dto.response;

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
        return new GetQuestionPostVoteCountResponse(
                questionPostId,
                authorId,
                voteCount);
    }
}
