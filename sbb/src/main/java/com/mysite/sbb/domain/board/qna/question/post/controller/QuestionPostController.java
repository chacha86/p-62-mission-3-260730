package com.mysite.sbb.domain.board.qna.question.post.controller;

import com.mysite.sbb.domain.board.qna.question.post.constant.QuestionPostConstraint;
import com.mysite.sbb.domain.board.qna.question.post.dto.*;
import com.mysite.sbb.domain.board.qna.question.post.entity.QuestionPost;
import com.mysite.sbb.domain.board.qna.question.post.service.QuestionPostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(QuestionPostConstraint.QUESTION_POST_ROOT_URL)
public class QuestionPostController {
    private final QuestionPostService service;

    @GetMapping
    public ResponseEntity<List<GetQuestionPostResponse>> getQuestionPosts() {
        List<GetQuestionPostResponse> responses =
                service.getAllPosts().stream()
                        .map(GetQuestionPostResponse::from)
                        .toList();
        return ResponseEntity.ok().body(responses);
    }

    @PostMapping
    public ResponseEntity<CreateQuestionPostResponse> createQuestionPost(
            @Valid @RequestBody CreateQuestionPostRequest request) {
        QuestionPost post = service.createPost(request);
        URI uri = buildQuestionPostUri(post.getId());
        return ResponseEntity.created(uri).body(CreateQuestionPostResponse.from(post));
    }

    @GetMapping(QuestionPostConstraint.ID_PATH_VARIABLE_URL)
    public ResponseEntity<GetQuestionPostResponse> getQuestionPost(@PathVariable Long id) {
        QuestionPost post = service.getPost(id);
        return ResponseEntity.ok().body(GetQuestionPostResponse.from(post));
    }

    @PatchMapping(QuestionPostConstraint.ID_PATH_VARIABLE_URL)
    public ResponseEntity<UpdateQuestionPostResponse> updateQuestionPost(
            @PathVariable Long id,
            @Valid @RequestBody UpdateQuestionPostRequest request) {
        QuestionPost post = service.updatePost(id, request);
        return ResponseEntity.ok().body(UpdateQuestionPostResponse.from(post));
    }

    @DeleteMapping(QuestionPostConstraint.ID_PATH_VARIABLE_URL)
    public ResponseEntity<Void> deleteQuestionPost(@PathVariable Long id) {
        service.deletePost(id);
        return ResponseEntity.noContent().build();
    }

    private URI buildQuestionPostUri(Long id) {
        return ServletUriComponentsBuilder.fromCurrentRequest()
                .path(QuestionPostConstraint.ID_PATH_VARIABLE_URL)
                .buildAndExpand(id)
                .toUri();
    }
}
