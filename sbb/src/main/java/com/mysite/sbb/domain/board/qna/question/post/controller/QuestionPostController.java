package com.mysite.sbb.domain.board.qna.question.post.controller;

import com.mysite.sbb.domain.board.qna.question.post.constant.QuestionPostConstraint;
import com.mysite.sbb.domain.board.qna.question.post.dto.request.CreateQuestionPostRequest;
import com.mysite.sbb.domain.board.qna.question.post.dto.request.UpdateQuestionPostRequest;
import com.mysite.sbb.domain.board.qna.question.post.dto.request.UpdateQuestionPostViewCountResponse;
import com.mysite.sbb.domain.board.qna.question.post.dto.response.*;
import com.mysite.sbb.domain.board.qna.question.post.entity.QuestionPost;
import com.mysite.sbb.domain.board.qna.question.post.entity.QuestionPostVote;
import com.mysite.sbb.domain.board.qna.question.post.service.QuestionPostService;
import com.mysite.sbb.global.dto.RequestUserInfo;
import com.mysite.sbb.global.security.user.CustomUserDetails;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(QuestionPostConstraint.QUESTION_POST_ROOT_URL)
public class QuestionPostController {
    private final QuestionPostService service;

    @GetMapping
    public ResponseEntity<Page<GetQuestionPostResponse>> getAllPosts(
            @PageableDefault(page = 0, size = 10, sort = "createdDate",
                    direction = Sort.Direction.DESC) Pageable pageable) {
        Page<GetQuestionPostResponse> responses = service.findAllWithPaging(pageable)
                .map(post -> GetQuestionPostResponse.from(
                        post, service.getVoteCount(post.getId())));
        return ResponseEntity.ok(responses);
    }

    @GetMapping(QuestionPostConstraint.ID_PATH_VARIABLE_URL)
    public ResponseEntity<GetQuestionPostResponse> getPost(@PathVariable Long id) {
        QuestionPost post = service.findById(id);
        Long voteCount = service.getVoteCount(id);
        return ResponseEntity.ok(GetQuestionPostResponse.from(post, voteCount));
    }

    @PatchMapping(QuestionPostConstraint.QUESTION_POST_VIEW_WITH_POST_ID)
    public ResponseEntity<UpdateQuestionPostViewCountResponse>
    increaseAndUpdateViewCount(@PathVariable Long id) {
        QuestionPost post = service.increaseAndUpdateViewCount(id);
        return ResponseEntity.ok(UpdateQuestionPostViewCountResponse.from(post));
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping
    public ResponseEntity<CreateQuestionPostResponse> createPost(
            @Valid @RequestBody CreateQuestionPostRequest request,
            @AuthenticationPrincipal CustomUserDetails user) {
        QuestionPost post = service.createPost(request, user.getUserId());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(CreateQuestionPostResponse.from(post));
    }

    @PreAuthorize("isAuthenticated()")
    @PatchMapping(QuestionPostConstraint.ID_PATH_VARIABLE_URL)
    public ResponseEntity<UpdateQuestionPostResponse> updatePost(
            @PathVariable Long id,
            @Valid @RequestBody UpdateQuestionPostRequest request,
            @AuthenticationPrincipal CustomUserDetails user) {
        QuestionPost post = service.updatePost(id, request, RequestUserInfo.from(user));
        UpdateQuestionPostResponse response = UpdateQuestionPostResponse.from(post);
        return ResponseEntity.ok(response);
    }

    @PreAuthorize("isAuthenticated()")
    @DeleteMapping(QuestionPostConstraint.ID_PATH_VARIABLE_URL)
    public ResponseEntity<Void> deletePost(
            @PathVariable Long id,
            @AuthenticationPrincipal CustomUserDetails user) {
        service.deletePost(id, RequestUserInfo.from(user));
        return ResponseEntity.noContent().build();
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping(QuestionPostConstraint.QUESTION_POST_VOTE_WITH_POST_ID)
    public ResponseEntity<VoteQuestionPostResponse> votePost(
            @PathVariable Long id,
            @AuthenticationPrincipal CustomUserDetails user) {
        QuestionPostVote vote = service.addVote(id, user.getUserId());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(VoteQuestionPostResponse.from(vote));
    }

    @GetMapping(QuestionPostConstraint.QUESTION_POST_VOTE_WITH_POST_ID)
    public ResponseEntity<GetQuestionPostVoteCountResponse> getVoteCount(
            @PathVariable Long id) {
        Long voteCount = service.getVoteCount(id);
        Long authorId = service.findById(id).getAuthor().getId();
        return ResponseEntity.ok(
                GetQuestionPostVoteCountResponse.of(id, authorId, voteCount));
    }

    @PreAuthorize("isAuthenticated()")
    @DeleteMapping(QuestionPostConstraint.QUESTION_POST_VOTE_WITH_POST_ID)
    public ResponseEntity<Void> deleteVote(
            @PathVariable Long id,
            @AuthenticationPrincipal CustomUserDetails user) {
        service.deleteVote(id, RequestUserInfo.from(user));
        return ResponseEntity.noContent().build();
    }
}
