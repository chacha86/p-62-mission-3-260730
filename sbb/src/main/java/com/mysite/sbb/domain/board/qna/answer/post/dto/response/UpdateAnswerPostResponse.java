package com.mysite.sbb.domain.board.qna.answer.post.dto.response;

import com.mysite.sbb.domain.board.qna.answer.post.entity.AnswerPost;

import java.time.LocalDateTime;

public record UpdateAnswerPostResponse(
        Long id,
        String content,
        Long authorId,
        Long questionId,
        LocalDateTime modifiedDate
) {
    public static UpdateAnswerPostResponse from(AnswerPost answerPost) {
        return new UpdateAnswerPostResponse(
                answerPost.getId(),
                answerPost.getContent(),
                answerPost.getAuthor().getId(),
                answerPost.getQuestionPost().getId(),
                answerPost.getModifiedDate()
        );
    }
}
