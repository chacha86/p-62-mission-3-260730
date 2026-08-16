package com.mysite.sbb.domain.board.qna.question.reply.dto.request;

import com.mysite.sbb.domain.board.qna.question.reply.constant.QuestionReplyConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record QuestionReplyRequest(

        @NotBlank(message = QuestionReplyConstraint.QUESTION_REPLY_BLANK_ERROR)
        @Size(min = QuestionReplyConstraint.QUESTION_REPLY_MIN_LENGTH,
                max = QuestionReplyConstraint.QUESTION_REPLY_MAX_LENGTH,
                message = QuestionReplyConstraint.QUESTION_REPLY_LENGTH_ERROR)
        String content

) {
}
