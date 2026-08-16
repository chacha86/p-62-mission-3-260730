package com.mysite.sbb.domain.board.qna.answer.post.dto.request;

import com.mysite.sbb.domain.board.qna.answer.post.constant.AnswerPostConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateAnswerPostRequest(
        @NotBlank(message = AnswerPostConstraint.CONTENT_BLANK_ERROR)
        @Size(min = AnswerPostConstraint.CONTENT_MIN_LENGTH,
                max = AnswerPostConstraint.CONTENT_MAX_LENGTH,
                message = AnswerPostConstraint.CONTENT_LENGTH_ERROR)
        String content
) {
}
