package com.mysite.sbb.domain.board.qna.question.post.controller;

import com.mysite.sbb.domain.board.qna.question.post.constant.QuestionPostConstraint;
import com.mysite.sbb.domain.board.qna.question.post.dto.request.CreateQuestionPostRequest;
import com.mysite.sbb.domain.board.qna.question.post.dto.request.UpdateQuestionPostRequest;
import com.mysite.sbb.domain.board.qna.question.post.dto.response.*;
import com.mysite.sbb.domain.board.qna.question.post.entity.QuestionPost;
import com.mysite.sbb.domain.board.qna.question.post.entity.QuestionPostVote;
import com.mysite.sbb.domain.board.qna.question.post.service.QuestionPostService;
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
@RequestMapping(QuestionPostConstraint.QUESTION_POST_ROOT_URL)
public class QuestionPostController {
    private final QuestionPostService service;

    @GetMapping
    public ResponseEntity<List<GetQuestionPostResponse>> getAllPosts() {
        List<GetQuestionPostResponse> responses =
                service.findAll().stream()
                        .map(GetQuestionPostResponse::from)
                        .toList();
        return ResponseEntity.ok(responses);
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping
    public ResponseEntity<CreateQuestionPostResponse> createPost(
            @Valid @RequestBody CreateQuestionPostRequest request) {
        QuestionPost post = service.createPost(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(CreateQuestionPostResponse.from(post));
    }

    @GetMapping(QuestionPostConstraint.ID_PATH_VARIABLE_URL)
    public ResponseEntity<GetQuestionPostResponse> getPost(@PathVariable Long id) {
        QuestionPost post = service.findById(id);
        return ResponseEntity.ok(GetQuestionPostResponse.from(post));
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
        QuestionPostVote vote = service.addVote(id, user.getUser());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(VoteQuestionPostResponse.from(vote));
    }

    @GetMapping(QuestionPostConstraint.QUESTION_POST_VOTE_WITH_POST_ID)
    public ResponseEntity<GetQuestionPostVoteCountResponse> getVoteCount(
            @PathVariable Long id) {
        Long voteCount = service.getVoteCount(id);
        Long authorId = service.findById(id).getAuthorId();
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
