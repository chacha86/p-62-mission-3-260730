package com.mysite.sbb.domain.board.category.service;

import com.mysite.sbb.domain.board.category.dto.request.PostCategoryRequest;
import com.mysite.sbb.domain.board.category.entity.PostCategory;
import com.mysite.sbb.domain.board.category.repository.PostCategoryRepository;
import com.mysite.sbb.global.dto.RequestUserInfo;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostCategoryService {
    private final PostCategoryRepository repository;

    public List<PostCategory> getAllPostCategories() {
        return repository.findAllByOrderByIdAsc();
    }

    public PostCategory getPostCategoryById(Long id) {
        return repository.findById(id).orElseThrow(
                () -> new EntityNotFoundException(
                        "카테고리가 존재하지 않습니다. (id: " + id + ")")
        );
    }

    @Transactional
    public PostCategory createPostCategory(
            PostCategoryRequest request, RequestUserInfo admin) {
        validateAdmin(admin);
        checkDuplicateName(request.name());
        return repository.save(new PostCategory(request.name()));
    }

    @Transactional
    public PostCategory updatePostCategory(
            Long id, PostCategoryRequest request, RequestUserInfo admin) {
        validateAdmin(admin);
        checkDuplicateName(request.name());
        PostCategory postCategory = getPostCategoryById(id);
        postCategory.update(request.name());
        return repository.save(postCategory);
    }

    @Transactional
    public void deletePostCategory(Long id, RequestUserInfo admin) {
        validateAdmin(admin);
        PostCategory postCategory = getPostCategoryById(id);
        repository.delete(postCategory);
    }

    private void checkDuplicateName(String name) {
        if (repository.existsByName(name)) {
            throw new DuplicateKeyException("이미 존재하는 카테고리입니다.");
        }
    }

    private void validateAdmin(RequestUserInfo admin) {
        if (!admin.role().isAdmin()) {
            throw new AccessDeniedException("관리자 권한이 없습니다.");
        }
    }
}
