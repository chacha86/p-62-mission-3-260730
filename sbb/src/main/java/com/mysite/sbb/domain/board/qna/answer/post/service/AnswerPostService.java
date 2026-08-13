package com.mysite.sbb.domain.board.qna.answer.post.service;

import com.mysite.sbb.domain.board.qna.answer.post.dto.CreateAnswerPostRequest;
import com.mysite.sbb.domain.board.qna.answer.post.dto.UpdateAnswerPostRequest;
import com.mysite.sbb.domain.board.qna.answer.post.entity.AnswerPost;
import com.mysite.sbb.domain.board.qna.answer.post.repository.AnswerPostRepository;
import com.mysite.sbb.domain.board.qna.question.post.entity.QuestionPost;
import com.mysite.sbb.domain.board.qna.question.post.repository.QuestionPostRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class AnswerPostService {
    private final AnswerPostRepository answerPostRepository;
    private final QuestionPostRepository questionPostRepository;

    @Transactional
    public AnswerPost createPost(Long questionId, CreateAnswerPostRequest request) {
        QuestionPost question = questionPostRepository.findById(questionId)
                .orElseThrow(() ->
                        new NoSuchElementException("해당 질문이 존재하지 않습니다."));

        return answerPostRepository.save(request.toEntity(question));
    }

    public AnswerPost findById(Long answerId) {
        return answerPostRepository.findById(answerId)
                .orElseThrow(() ->
                        new NoSuchElementException("해당 답변이 존재하지 않습니다."));
    }

    public List<AnswerPost> findAll(Long questionId) {
        return answerPostRepository
                .findAllByQuestionPost_IdOrderByCreatedDate(questionId);
    }

    @Transactional
    public AnswerPost updatePost(Long answerId, UpdateAnswerPostRequest request) {
        AnswerPost answer = findById(answerId);
        answer.update(request.content());
        return answerPostRepository.save(answer);
    }

    @Transactional
    public void deletePost(Long answerId) {
        AnswerPost answer = findById(answerId);
        answerPostRepository.delete(answer);
    }
}
