package com.mysite.sbb.domain.board.category.dto.request;

import com.mysite.sbb.domain.board.category.constant.PostCategoryConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PostCategoryRequest(
        @NotBlank(message = PostCategoryConstraint.NAME_BLANK_MESSAGE)
        @Size(min = PostCategoryConstraint.MIN_NAME_LENGTH,
                max = PostCategoryConstraint.MAX_NAME_LENGTH,
                message = PostCategoryConstraint.NAME_LENGTH_MESSAGE)
        String name
) {
}
