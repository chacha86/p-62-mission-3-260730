package com.mysite.sbb.domain.board.category.controller;

import com.mysite.sbb.domain.board.category.constant.PostCategoryConstraint;
import com.mysite.sbb.domain.board.category.dto.request.PostCategoryRequest;
import com.mysite.sbb.domain.board.category.dto.response.CreatePostCategoryResponse;
import com.mysite.sbb.domain.board.category.dto.response.GetPostCategoryResponse;
import com.mysite.sbb.domain.board.category.service.PostCategoryService;
import com.mysite.sbb.global.dto.RequestUserInfo;
import com.mysite.sbb.global.security.user.CustomUserDetails;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(PostCategoryConstraint.POST_CATEGORY_API_URL)
public class PostCategoryController {
    private final PostCategoryService service;

    @GetMapping
    public ResponseEntity<List<GetPostCategoryResponse>> getAllPostCategories() {
        List<GetPostCategoryResponse> responses =
                service.getAllPostCategories().stream()
                        .map(GetPostCategoryResponse::from)
                        .toList();
        return ResponseEntity.status(HttpStatus.CREATED).body(responses);
    }

    @GetMapping(PostCategoryConstraint.ID_PATH_VARIABLE)
    public ResponseEntity<GetPostCategoryResponse> getPostCategoryById(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                GetPostCategoryResponse.from(
                        service.getPostCategoryById(id)));
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PostMapping
    public ResponseEntity<CreatePostCategoryResponse> createPostCategory(
            @Valid @RequestBody PostCategoryRequest request,
            @AuthenticationPrincipal CustomUserDetails admin) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(CreatePostCategoryResponse.of(
                        service.createPostCategory(
                                request, RequestUserInfo.from(admin))));
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PatchMapping(PostCategoryConstraint.ID_PATH_VARIABLE)
    public ResponseEntity<?> updatePostCategory(
            @PathVariable Long id,
            @Valid @RequestBody PostCategoryRequest request,
            @AuthenticationPrincipal CustomUserDetails admin) {
        return ResponseEntity.ok(
                GetPostCategoryResponse.from(
                        service.updatePostCategory(
                                id, request, RequestUserInfo.from(admin))));
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @DeleteMapping(PostCategoryConstraint.ID_PATH_VARIABLE)
    public ResponseEntity<Void> deletePostCategory(
            @PathVariable Long id,
            @AuthenticationPrincipal CustomUserDetails admin) {
        service.deletePostCategory(id, RequestUserInfo.from(admin));
        return ResponseEntity.noContent().build();
    }
}
