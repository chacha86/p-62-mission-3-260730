package com.mysite.sbb.domain.board.qna.answer.post.dto.response;

import com.mysite.sbb.domain.board.qna.answer.post.entity.AnswerPost;
import com.mysite.sbb.global.dto.AuthorInfo;

import java.time.LocalDateTime;

public record GetAnswerPostResponse(
        Long id,
        String content,
        AuthorInfo author,
        Long questionId,
        LocalDateTime createdDate,
        LocalDateTime modifiedDate
) {
    public static GetAnswerPostResponse from(AnswerPost post) {
        return new GetAnswerPostResponse(
                post.getId(),
                post.getContent(),
                AuthorInfo.from(post.getAuthor()),
                post.getQuestionPost().getId(),
                post.getCreatedDate(),
                post.getModifiedDate()
        );
    }
}

