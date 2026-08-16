package com.mysite.sbb.domain.board.qna.answer.post.dto.request;

import com.mysite.sbb.domain.board.qna.answer.post.constant.AnswerPostConstraint;
import com.mysite.sbb.domain.board.qna.answer.post.entity.AnswerPost;
import com.mysite.sbb.domain.board.qna.question.post.entity.QuestionPost;
import com.mysite.sbb.domain.user.entity.SiteUser;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateAnswerPostRequest(
        @NotBlank(message = AnswerPostConstraint.CONTENT_BLANK_ERROR)
        @Size(min = AnswerPostConstraint.CONTENT_MIN_LENGTH,
                max = AnswerPostConstraint.CONTENT_MAX_LENGTH,
                message = AnswerPostConstraint.CONTENT_LENGTH_ERROR)
        String content
) {
    public AnswerPost toEntity(QuestionPost question, SiteUser author) {
        return AnswerPost.builder()
                .content(content)
                .question(question)
                .author(author)
                .build();
    }
}
