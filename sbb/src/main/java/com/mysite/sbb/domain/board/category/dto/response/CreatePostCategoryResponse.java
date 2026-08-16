package com.mysite.sbb.domain.board.category.dto.response;

import com.mysite.sbb.domain.board.category.entity.PostCategory;
import lombok.AccessLevel;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder(access = AccessLevel.PRIVATE)
public record CreatePostCategoryResponse(
        Long id,
        String name,
        LocalDateTime createdDate
) {
    public static CreatePostCategoryResponse of(PostCategory postCategory) {
        return CreatePostCategoryResponse.builder()
                .id(postCategory.getId())
                .name(postCategory.getName())
                .createdDate(postCategory.getCreatedDate())
                .build();
    }
}
