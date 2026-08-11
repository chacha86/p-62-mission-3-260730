package com.mysite.sbb.domain.general.content.controller;

import com.mysite.sbb.domain.general.content.dto.GeneralDiscussionRequest;
import com.mysite.sbb.domain.general.content.dto.GeneralDiscussionResponse;
import com.mysite.sbb.domain.general.content.entity.GeneralDiscussion;
import com.mysite.sbb.domain.general.content.service.GeneralDiscussionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/general-discussions")
public class GeneralDiscussionController {
    private final GeneralDiscussionService service;

    @PostMapping("/")
    public ResponseEntity<GeneralDiscussionResponse> createContent(
            @Valid GeneralDiscussionRequest request
    ) {
        GeneralDiscussion discussion = service.createDiscussion(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(discussion.getId())
                .toUri();

        return ResponseEntity.created(location)
                .body(GeneralDiscussionResponse.from(discussion));
    }

    @GetMapping("/{id}")
    public ResponseEntity<GeneralDiscussionResponse> getDiscussion(Long id) {
        return ResponseEntity.ok(GeneralDiscussionResponse.from(
                service.getDiscussion(id)));
    }

    @GetMapping("/")
    public ResponseEntity<List<GeneralDiscussionResponse>> getAllDiscussions() {
        List<GeneralDiscussionResponse> responses = service.getAllDiscussions().stream()
                .map(GeneralDiscussionResponse::from)
                .toList();
        return ResponseEntity.ok(responses);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<GeneralDiscussionResponse> updateDiscussion(
            @PathVariable Long id,
            @Valid GeneralDiscussionRequest request
    ) {
        return ResponseEntity.ok(GeneralDiscussionResponse.from(
                service.updateDiscussion(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDiscussion(@PathVariable Long id) {
        service.deleteDiscussion(id);
        return ResponseEntity.ok().build();
    }
}
