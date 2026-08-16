package com.mysite.sbb.domain.board.qna.answer.post.controller;

import com.mysite.sbb.domain.board.qna.answer.post.constant.AnswerPostConstraint;
import com.mysite.sbb.domain.board.qna.answer.post.dto.request.CreateAnswerPostRequest;
import com.mysite.sbb.domain.board.qna.answer.post.dto.request.UpdateAnswerPostRequest;
import com.mysite.sbb.domain.board.qna.answer.post.dto.response.*;
import com.mysite.sbb.domain.board.qna.answer.post.entity.AnswerPost;
import com.mysite.sbb.domain.board.qna.answer.post.entity.AnswerPostVote;
import com.mysite.sbb.domain.board.qna.answer.post.service.AnswerPostService;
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
public class AnswerPostController {
    private final AnswerPostService service;

    @GetMapping(AnswerPostConstraint.ANSWER_POST_OF_QUESTION_POST_URL)
    public ResponseEntity<Page<GetAnswerPostResponse>> getAllPosts(
            @PathVariable Long questionId,
            @PageableDefault(page = 0, size = 10, sort = "createdDate",
                    direction = Sort.Direction.DESC) Pageable pageable) {

        Page<GetAnswerPostResponse> responses =
                service.findAllWithPaging(questionId, pageable)
                        .map(post -> GetAnswerPostResponse.from(
                                post, service.getVoteCount(post.getId())));
        return ResponseEntity.ok(responses);
    }

    @GetMapping(AnswerPostConstraint.ANSWER_POST_WITH_ID_PATH_VARIABLE)
    public ResponseEntity<GetAnswerPostResponse> getPost(@PathVariable Long answerId) {
        AnswerPost post = service.findById(answerId);
        Long voteCount = service.getVoteCount(answerId);
        return ResponseEntity.ok(GetAnswerPostResponse.from(post, voteCount));
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping(AnswerPostConstraint.ANSWER_POST_OF_QUESTION_POST_URL)
    public ResponseEntity<CreateAnswerPostResponse> createPost(
            @PathVariable Long questionId,
            @Valid @RequestBody CreateAnswerPostRequest request,
            @AuthenticationPrincipal CustomUserDetails user) {

        CreateAnswerPostResponse response =
                CreateAnswerPostResponse.from(
                        service.createPost(questionId, request, user.getUserId()));

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    @PreAuthorize("isAuthenticated()")
    @PatchMapping(AnswerPostConstraint.ANSWER_POST_WITH_ID_PATH_VARIABLE)
    public ResponseEntity<UpdateAnswerPostResponse> updatePost(
            @PathVariable Long answerId,
            @Valid @RequestBody UpdateAnswerPostRequest request,
            @AuthenticationPrincipal CustomUserDetails user) {
        return ResponseEntity.ok(
                UpdateAnswerPostResponse.from(
                        service.updatePost(answerId, request, RequestUserInfo.from(user))));
    }

    @PreAuthorize("isAuthenticated()")
    @DeleteMapping(AnswerPostConstraint.ANSWER_POST_WITH_ID_PATH_VARIABLE)
    public ResponseEntity<Void> deletePost(
            @PathVariable Long answerId,
            @AuthenticationPrincipal CustomUserDetails user) {
        service.deletePost(answerId, RequestUserInfo.from(user));
        return ResponseEntity.noContent().build();
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping(AnswerPostConstraint.ANSWER_POST_VOTE_OF_ANSWER_POST_URL)
    public ResponseEntity<VoteAnswerPostResponse> votePost(
            @PathVariable Long answerId,
            @AuthenticationPrincipal CustomUserDetails user) {
        AnswerPostVote vote = service.addVote(answerId, user.getUserId());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(VoteAnswerPostResponse.from(vote));
    }

    @GetMapping(AnswerPostConstraint.ANSWER_POST_VOTE_OF_ANSWER_POST_URL)
    public ResponseEntity<GetAnswerPostVoteCountResponse> getVoteCount(
            @PathVariable Long answerId) {
        Long voteCount = service.getVoteCount(answerId);
        Long authorId = service.findById(answerId).getAuthor().getId();
        return ResponseEntity.ok(
                GetAnswerPostVoteCountResponse.of(answerId, authorId, voteCount));
    }

    @PreAuthorize("isAuthenticated()")
    @DeleteMapping(AnswerPostConstraint.ANSWER_POST_VOTE_OF_ANSWER_POST_URL)
    public ResponseEntity<Void> deleteVote(
            @PathVariable Long answerId,
            @AuthenticationPrincipal CustomUserDetails user) {
        service.deleteVote(answerId, RequestUserInfo.from(user));
        return ResponseEntity.noContent().build();
    }
}
