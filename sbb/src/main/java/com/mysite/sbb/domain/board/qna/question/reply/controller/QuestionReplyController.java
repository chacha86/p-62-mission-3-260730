package com.mysite.sbb.domain.board.qna.question.reply.controller;

import com.mysite.sbb.domain.board.qna.question.reply.constant.QuestionReplyConstraint;
import com.mysite.sbb.domain.board.qna.question.reply.dto.request.QuestionReplyRequest;
import com.mysite.sbb.domain.board.qna.question.reply.dto.response.*;
import com.mysite.sbb.domain.board.qna.question.reply.entity.QuestionReply;
import com.mysite.sbb.domain.board.qna.question.reply.service.QuestionReplyService;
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
@RequestMapping(QuestionReplyConstraint.QUESTION_REPLY_WITH_POST_URL)
public class QuestionReplyController {
    private final QuestionReplyService service;

    @GetMapping
    public ResponseEntity<Page<GetQuestionReplyResponse>> getAllRepliesByPost(
            @PathVariable Long questionId,
            @PageableDefault(page = 0, size = 10, sort = "createdDate",
                    direction = Sort.Direction.ASC) Pageable pageable) {
        return ResponseEntity.ok(
                service.findAll(questionId, pageable)
                        .map(GetQuestionReplyResponse::from));
    }

    @GetMapping(QuestionReplyConstraint.QUESTION_REPLY_PATH_VARIABLE)
    public ResponseEntity<GetQuestionReplyResponse> getReplyByPost(
            @PathVariable Long replyId) {
        return ResponseEntity.ok(
                GetQuestionReplyResponse.from(
                        service.findById(replyId)));
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping
    public ResponseEntity<CreateParentQuestionReplyResponse> createParentReplyByPost(
            @PathVariable Long questionId,
            @Valid @RequestBody QuestionReplyRequest request,
            @AuthenticationPrincipal CustomUserDetails user) {
        QuestionReply reply = service.createParentReplyByPost(
                questionId, request, user.getUserId());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(CreateParentQuestionReplyResponse.from(reply));
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping(QuestionReplyConstraint.QUESTION_REPLY_PATH_VARIABLE)
    public ResponseEntity<CreateChildQuestionReplyResponse> createChildReplyByParent(
            @PathVariable Long replyId,
            @Valid @RequestBody QuestionReplyRequest request,
            @AuthenticationPrincipal CustomUserDetails user) {
        QuestionReply reply = service.createChildReplyByParent(
                replyId, request, user.getUserId());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(CreateChildQuestionReplyResponse.from(reply));
    }

    @PreAuthorize("isAuthenticated()")
    @PatchMapping(QuestionReplyConstraint.QUESTION_REPLY_PATH_VARIABLE)
    public ResponseEntity<UpdateQuestionReplyResponse> updateReply(
            @PathVariable Long replyId,
            @Valid @RequestBody QuestionReplyRequest request,
            @AuthenticationPrincipal CustomUserDetails user) {
        QuestionReply reply = service.updateReplyByPost(
                replyId, request, RequestUserInfo.from(user));
        return ResponseEntity.ok(
                UpdateQuestionReplyResponse.from(reply));
    }

    @PreAuthorize("isAuthenticated()")
    @PatchMapping(QuestionReplyConstraint.QUESTION_REPLY_WITH_SHALLOW_DELETE_URL)
    public ResponseEntity<ShallowDeleteQuestionReplyResponse> shallowDeleteReply(
            @PathVariable Long replyId,
            @AuthenticationPrincipal CustomUserDetails user) {
        QuestionReply reply =
                service.shallowDeleteReply(replyId, RequestUserInfo.from(user));
        return ResponseEntity.ok(
                ShallowDeleteQuestionReplyResponse.from(reply));
    }

    @PreAuthorize("isAuthenticated()")
    @DeleteMapping(QuestionReplyConstraint.QUESTION_REPLY_WITH_DEEP_DELETE_URL)
    public ResponseEntity<Void> deepDeleteReply(
            @PathVariable Long replyId,
            @AuthenticationPrincipal CustomUserDetails user) {
        service.deepDeleteReply(replyId, RequestUserInfo.from(user));
        return ResponseEntity.noContent().build();
    }
}


