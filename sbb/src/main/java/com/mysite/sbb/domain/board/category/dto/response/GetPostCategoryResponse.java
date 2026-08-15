package com.mysite.sbb.domain.board.category.dto.response;

import com.mysite.sbb.domain.board.category.entity.PostCategory;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder(access = lombok.AccessLevel.PRIVATE)
public record GetPostCategoryResponse(
        Long id,
        String name,
        LocalDateTime createdDate,
        LocalDateTime modifiedDate
) {
    public static GetPostCategoryResponse from(PostCategory category) {
        return GetPostCategoryResponse.builder()
                .id(category.getId())
                .name(category.getName())
                .createdDate(category.getCreatedDate())
                .modifiedDate(category.getModifiedDate())
                .build();
    }
}
