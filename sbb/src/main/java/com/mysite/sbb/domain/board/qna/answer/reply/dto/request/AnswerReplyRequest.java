package com.mysite.sbb.domain.board.qna.answer.reply.dto.request;

import com.mysite.sbb.domain.board.qna.answer.reply.constant.AnswerReplyConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AnswerReplyRequest(
        @NotBlank(message = AnswerReplyConstraint.CONTENT_BLANK_ERROR)
        @Size(min = AnswerReplyConstraint.CONTENT_MIN_LENGTH,
                max = AnswerReplyConstraint.CONTENT_MAX_LENGTH,
                message = AnswerReplyConstraint.CONTENT_LENGTH_ERROR)
        String content
) {}
