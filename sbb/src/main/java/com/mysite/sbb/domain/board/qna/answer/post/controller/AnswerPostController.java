package com.mysite.sbb.domain.board.qna.answer.post.controller;

import com.mysite.sbb.domain.board.qna.answer.post.constant.AnswerPostConstraint;
import com.mysite.sbb.domain.board.qna.answer.post.dto.*;
import com.mysite.sbb.domain.board.qna.answer.post.service.AnswerPostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class AnswerPostController {
    private final AnswerPostService service;

    @GetMapping(AnswerPostConstraint.ANSWER_POST_OF_QUESTION_POST_URL)
    public ResponseEntity<List<GetAnswerPostResponse>> getAllPosts(
            @PathVariable Long questionId) {
        List<GetAnswerPostResponse> responses =
                service.findAll(questionId).stream()
                        .map(GetAnswerPostResponse::from)
                        .toList();
        return ResponseEntity.ok(responses);
    }

    @PostMapping(AnswerPostConstraint.ANSWER_POST_OF_QUESTION_POST_URL)
    public ResponseEntity<CreateAnswerPostResponse> createPost(
            @PathVariable Long questionId,
            @Valid @RequestBody CreateAnswerPostRequest request) {

        CreateAnswerPostResponse response =
                CreateAnswerPostResponse.from(
                        service.createPost(questionId, request));

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping(AnswerPostConstraint.ANSWER_POST_WITH_ID_PATH_VARIABLE)
    public ResponseEntity<GetAnswerPostResponse> getPost(@PathVariable Long answerId) {
        return ResponseEntity.ok(
                GetAnswerPostResponse.from(
                        service.findById(answerId)));
    }

    @PatchMapping(AnswerPostConstraint.ANSWER_POST_WITH_ID_PATH_VARIABLE)
    public ResponseEntity<UpdateAnswerPostResponse> updatePost(
            @PathVariable Long answerId,
            @Valid @RequestBody UpdateAnswerPostRequest request) {
        return ResponseEntity.ok(
                UpdateAnswerPostResponse.from(
                        service.updatePost(answerId, request)));
    }

    @DeleteMapping(AnswerPostConstraint.ANSWER_POST_WITH_ID_PATH_VARIABLE)
    public ResponseEntity<Void> deletePost(@PathVariable Long answerId) {
        service.deletePost(answerId);
        return ResponseEntity.noContent().build();
    }
}
