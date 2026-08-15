package com.mysite.sbb.domain.board.qna.answer.reply.controller;

import com.mysite.sbb.domain.board.qna.answer.reply.constant.AnswerReplyConstraint;
import com.mysite.sbb.domain.board.qna.answer.reply.dto.request.AnswerReplyRequest;
import com.mysite.sbb.domain.board.qna.answer.reply.dto.response.*;
import com.mysite.sbb.domain.board.qna.answer.reply.entity.AnswerReply;
import com.mysite.sbb.domain.board.qna.answer.reply.service.AnswerReplyService;
import com.mysite.sbb.global.dto.RequestUserInfo;
import com.mysite.sbb.global.security.user.CustomUserDetails;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(AnswerReplyConstraint.ANSWER_REPLY_ROOT_URL)
public class AnswerReplyController {
    private final AnswerReplyService service;

    @GetMapping
    public ResponseEntity<List<GetAnswerReplyResponse>> getAllRepliesByPost(
            @PathVariable Long postId) {
        List<GetAnswerReplyResponse> responses = service.findAll(postId).stream()
                .map(GetAnswerReplyResponse::from)
                .toList();
        return ResponseEntity.ok(responses);
    }

    @GetMapping(AnswerReplyConstraint.ANSWER_REPLY_POST_ID_PATH_VARIABLE)
    public ResponseEntity<GetAnswerReplyResponse> getReply(@PathVariable Long replyId) {
        GetAnswerReplyResponse response =
                GetAnswerReplyResponse.from(service.findById(replyId));
        return ResponseEntity.ok(response);
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping
    public ResponseEntity<CreateParentAnswerReplyResponse> createParentReplyByPost(
            @PathVariable Long postId,
            @Valid @RequestBody AnswerReplyRequest request,
            @AuthenticationPrincipal CustomUserDetails user) {
        AnswerReply reply = service.createParentReplyByPost(
                postId, request, user.getSiteUser());
        return ResponseEntity.ok(CreateParentAnswerReplyResponse.from(reply));
    }

    @PreAuthorize("isAuthenticated()")
    @PostMapping(AnswerReplyConstraint.ANSWER_REPLY_POST_ID_PATH_VARIABLE)
    public ResponseEntity<CreateChildAnswerReplyResponse> createChildReplyByParent(
            @PathVariable Long replyId,
            @Valid @RequestBody AnswerReplyRequest request,
            @AuthenticationPrincipal CustomUserDetails user) {
        AnswerReply reply = service.createChildReplyByParent(
                replyId, request, user.getSiteUser());
        return ResponseEntity.ok(CreateChildAnswerReplyResponse.from(reply));
    }

    @PreAuthorize("isAuthenticated()")
    @PatchMapping(AnswerReplyConstraint.ANSWER_REPLY_POST_ID_PATH_VARIABLE)
    public ResponseEntity<UpdateAnswerReplyResponse> updateReply(
            @PathVariable Long replyId,
            @Valid @RequestBody AnswerReplyRequest request,
            @AuthenticationPrincipal CustomUserDetails user) {
        AnswerReply reply = service.updateReply(
                replyId, request, RequestUserInfo.from(user));
        return ResponseEntity.ok(UpdateAnswerReplyResponse.from(reply));
    }

    @PreAuthorize("isAuthenticated()")
    @PatchMapping(AnswerReplyConstraint.ANSWER_REPLY_WITH_SHALLOW_DELETE_URL)
    public ResponseEntity<ShallowDeleteAnswerReplyResponse> shallowDeleteReply(
            @PathVariable Long replyId,
            @AuthenticationPrincipal CustomUserDetails user) {
        AnswerReply reply = service.shallowDeleteReply(
                replyId, RequestUserInfo.from(user));
        return ResponseEntity.ok(ShallowDeleteAnswerReplyResponse.from(reply));
    }

    @PreAuthorize("isAuthenticated()")
    @DeleteMapping(AnswerReplyConstraint.ANSWER_REPLY_WITH_DEEP_DELETE_URL)
    public ResponseEntity<Void> deepDeleteReply(
            @PathVariable Long replyId,
            @AuthenticationPrincipal CustomUserDetails user) {
        service.deepDeleteReply(replyId, RequestUserInfo.from(user));
        return ResponseEntity.noContent().build();
    }
}
