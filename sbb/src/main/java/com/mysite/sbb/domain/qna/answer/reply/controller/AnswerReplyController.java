package com.mysite.sbb.domain.qna.answer.reply.controller;

import com.mysite.sbb.domain.qna.answer.reply.dto.AnswerReplyRequest;
import com.mysite.sbb.domain.qna.answer.reply.dto.AnswerReplyResponse;
import com.mysite.sbb.domain.qna.answer.reply.service.AnswerReplyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/answer/reply")
public class AnswerReplyController {
    private final AnswerReplyService answerReplyService;

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/create")
    public ResponseEntity<AnswerReplyResponse> create(
            @RequestBody AnswerReplyRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(AnswerReplyResponse.from(
                        answerReplyService.create(request)));
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/{id}")
    public ResponseEntity<AnswerReplyResponse> detail(
            @PathVariable Integer id) {
        return ResponseEntity.ok(AnswerReplyResponse.from(
                answerReplyService.get(id)));
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/list")
    public ResponseEntity<List<AnswerReplyResponse>> list() {
        List<AnswerReplyResponse> responses = answerReplyService.getList().stream()
                .map(AnswerReplyResponse::from)
                .toList();
        return ResponseEntity.ok(responses);
    }

    @PreAuthorize("isAuthenticated()")
    @PatchMapping("/modify/{id}")
    public ResponseEntity<AnswerReplyResponse> modify(
            @PathVariable Integer id,
            @RequestBody AnswerReplyRequest request) {
        return ResponseEntity.ok(AnswerReplyResponse.from(
                answerReplyService.modify(id, request)));
    }

    @PreAuthorize("isAuthenticated()")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        answerReplyService.delete(id);
        return ResponseEntity.ok().build();
    }
}
