package com.mysite.sbb.domain.board.qna.question.post.service;

import com.mysite.sbb.domain.board.qna.question.post.dto.CreateQuestionPostRequest;
import com.mysite.sbb.domain.board.qna.question.post.dto.UpdateQuestionPostRequest;
import com.mysite.sbb.domain.board.qna.question.post.entity.QuestionPost;
import com.mysite.sbb.domain.board.qna.question.post.repository.QuestionPostRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class QuestionPostService {
    private final QuestionPostRepository repository;

    @Transactional
    public QuestionPost createPost(CreateQuestionPostRequest request) {
        return repository.save(request.toEntity());
    }

    public QuestionPost getPost(Long id) {
        return findById(id);
    }

    public List<QuestionPost> getAllPosts() {
        return repository.findAll();
    }

    @Transactional
    public QuestionPost updatePost(Long id, UpdateQuestionPostRequest request) {
        QuestionPost post = findById(id);
        post.update(request.title(), request.content());
        return repository.save(post);
    }

    private QuestionPost findById(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new NoSuchElementException("해당 게시글이 존재하지 않습니다."));
    }

    public void deletePost(Long id) {
        repository.deleteById(id);
    }
}
