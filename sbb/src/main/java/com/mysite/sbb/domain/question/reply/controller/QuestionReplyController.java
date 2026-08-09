package com.mysite.sbb.domain.question.reply.controller;

import com.mysite.sbb.domain.question.reply.dto.QuestionReplyRequest;
import com.mysite.sbb.domain.question.reply.dto.QuestionReplyResponse;
import com.mysite.sbb.domain.question.reply.service.QuestionReplyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/question/reply")
public class QuestionReplyController {
    private final QuestionReplyService questionReplyService;

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/create")
    public ResponseEntity<QuestionReplyResponse> create(
            @Valid QuestionReplyRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(QuestionReplyResponse.from(
                        questionReplyService.create(request)));
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/{id}")
    public ResponseEntity<QuestionReplyResponse> detail(
            @PathVariable Integer id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(QuestionReplyResponse.from(
                        questionReplyService.get(id)));
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/list")
    public ResponseEntity<List<QuestionReplyResponse>> list() {
        List<QuestionReplyResponse> responses = questionReplyService.getList().stream()
                .map(QuestionReplyResponse::from)
                .toList();
        return ResponseEntity.status(HttpStatus.OK)
                .body(responses);
    }

    @PreAuthorize("isAuthenticated()")
    @PatchMapping("/modify/{id}")
    public ResponseEntity<QuestionReplyResponse> modify(
            @PathVariable Integer id,
            @Valid QuestionReplyRequest request) {
        return ResponseEntity.ok(QuestionReplyResponse.from(
                        questionReplyService.modify(id, request)));
    }

    @PreAuthorize("isAuthenticated()")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Integer id) {
        questionReplyService.delete(id);
        return ResponseEntity.ok().build();
    }
}
