package com.mysite.sbb.domain.general.reply.controller;

import com.mysite.sbb.domain.general.content.service.GeneralDiscussionService;
import com.mysite.sbb.domain.general.reply.dto.GeneralDiscussionReplyRequest;
import com.mysite.sbb.domain.general.reply.dto.GeneralDiscussionReplyResponse;
import com.mysite.sbb.domain.general.reply.entity.GeneralDiscussionReply;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/general-discussions/{contentId}/replies")
@RequiredArgsConstructor
public class GeneralDiscussionReplyController {
    private final GeneralDiscussionService service;

    @PostMapping("")
    public ResponseEntity<String> createReply(
            @PathVariable Long contentId,
            @RequestBody GeneralDiscussionReplyRequest request) {
        GeneralDiscussionReply reply = service.addReply(contentId, request);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{replyId}")
                .buildAndExpand(reply.getId())
                .toUri();

        return ResponseEntity.created(location).body(
                GeneralDiscussionReplyResponse.from(reply).toString());
    }

    @GetMapping("/{replyId}")
    public ResponseEntity<GeneralDiscussionReplyResponse> getReply(
            @PathVariable Long contentId, @PathVariable Long replyId) {
        GeneralDiscussionReply reply = service.getRelay(contentId, replyId);
        return ResponseEntity.ok(GeneralDiscussionReplyResponse.from(reply));
    }

    @GetMapping("/")
    public ResponseEntity<List<GeneralDiscussionReplyResponse>> getRepliesByContentId(
            @PathVariable Long contentId) {
        List<GeneralDiscussionReplyResponse> replies =
                service.getRepliesByContentId(contentId).stream()
                        .map(GeneralDiscussionReplyResponse::from)
                        .toList();
        return ResponseEntity.ok(replies);
    }

    @PatchMapping("/{replyId}")
    public ResponseEntity<GeneralDiscussionReplyResponse> updateReply(
            @PathVariable Long contentId, @PathVariable Long replyId,
            @RequestBody GeneralDiscussionReplyRequest request) {
        GeneralDiscussionReply reply = service.updateReply(contentId, replyId, request);
        return ResponseEntity.ok(GeneralDiscussionReplyResponse.from(reply));
    }

    @DeleteMapping("/{replyId}")
    public ResponseEntity<Void> deleteReply(
            @PathVariable Long contentId, @PathVariable Long replyId) {
        service.deleteReply(contentId, replyId);
        return ResponseEntity.noContent().build();
    }
}
