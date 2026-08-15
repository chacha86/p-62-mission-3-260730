package com.mysite.sbb.domain.board.qna.question.post.dto.request;

import com.mysite.sbb.domain.board.category.entity.PostCategory;
import com.mysite.sbb.domain.board.qna.question.post.entity.QuestionPost;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import static com.mysite.sbb.domain.board.qna.question.post.constant.QuestionPostConstraint.*;

public record CreateQuestionPostRequest(
        @NotBlank(message = TITLE_BLANK_ERROR)
        @Size(min = TITLE_MIN_LENGTH, max = TITLE_MAX_LENGTH,
                message = TITLE_LENGTH_ERROR)
        String title,

        @NotBlank(message = CONTENT_BLANK_ERROR)
        @Size(min = CONTENT_MIN_LENGTH, max = CONTENT_MAX_LENGTH,
                message = CONTENT_LENGTH_ERROR)
        String content,

        @NotBlank(message = CATEGORY_BLANK_ERROR)
        PostCategory category
) {
        public QuestionPost toEntity() {
            return QuestionPost.builder()
                    .title(title)
                    .content(content)
                    .category(category)
                    .build();
        }
}
