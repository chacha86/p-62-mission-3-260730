package com.mysite.sbb.domain.board.qna.answer.post.service;

import com.mysite.sbb.domain.board.qna.answer.post.dto.request.CreateAnswerPostRequest;
import com.mysite.sbb.domain.board.qna.answer.post.dto.request.UpdateAnswerPostRequest;
import com.mysite.sbb.domain.board.qna.answer.post.entity.AnswerPost;
import com.mysite.sbb.domain.board.qna.answer.post.entity.AnswerPostVote;
import com.mysite.sbb.domain.board.qna.answer.post.repository.AnswerPostRepository;
import com.mysite.sbb.domain.board.qna.answer.post.repository.AnswerPostVoteRepository;
import com.mysite.sbb.domain.board.qna.question.post.entity.QuestionPost;
import com.mysite.sbb.domain.board.qna.question.post.repository.QuestionPostRepository;
import com.mysite.sbb.domain.user.entity.SiteUser;
import com.mysite.sbb.global.dto.RequestUserInfo;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AnswerPostService {
    private final AnswerPostRepository answerPostRepository;
    private final AnswerPostVoteRepository answerPostVoteRepository;
    private final QuestionPostRepository questionPostRepository;
    private final com.mysite.sbb.domain.user.repository.SiteUserRepository siteUserRepository;

    @Transactional
    public AnswerPost createPost(Long questionId, CreateAnswerPostRequest request) {
        QuestionPost question = questionPostRepository.findById(questionId)
                .orElseThrow(() ->
                        new EntityNotFoundException("해당 질문이 존재하지 않습니다."));

        return answerPostRepository.save(request.toEntity(question));
    }

    public AnswerPost findById(Long answerId) {
        return answerPostRepository.findById(answerId)
                .orElseThrow(() ->
                        new EntityNotFoundException("해당 답변이 존재하지 않습니다."));
    }

    public Page<AnswerPost> findAllWithPaging(
            Long questionPostId, Pageable pageable) {
        return answerPostRepository
                .findAllByQuestionPost_Id(questionPostId, pageable);
    }

    @Transactional
    public AnswerPost updatePost(
            Long answerId, UpdateAnswerPostRequest request, RequestUserInfo user) {
        validatePostAuthorAndAdmin(findById(answerId), user);
        AnswerPost answer = findById(answerId);
        answer.update(request.content());
        return answerPostRepository.save(answer);
    }

    @Transactional
    public void deletePost(Long answerId, RequestUserInfo user) {
        validatePostAuthorAndAdmin(findById(answerId), user);
        AnswerPost answer = findById(answerId);
        answerPostRepository.delete(answer);
    }

    @Transactional
    public AnswerPostVote addVote(Long postId, Long userId) {
        if (answerPostVoteRepository
                .existsByAnswerPostIdAndAuthorId(postId, userId)) {
            throw new AccessDeniedException("이미 추천한 답변입니다.");
        }
        SiteUser user = siteUserRepository.getReferenceById(userId);
        return answerPostVoteRepository.save(
                new AnswerPostVote(findById(postId), user));
    }

    @Transactional
    public AnswerPostVote addVote(Long postId, SiteUser user) {
        if (answerPostVoteRepository
                .existsByAnswerPostIdAndAuthorId(postId, user.getId())) {
            throw new AccessDeniedException("이미 추천한 답변입니다.");
        }
        return answerPostVoteRepository.save(
                new AnswerPostVote(findById(postId), user));
    }

    public long getVoteCount(Long postId) {
        return answerPostVoteRepository.countByAnswerPostId(postId);
    }

    @Transactional
    public void deleteVote(Long postId, RequestUserInfo user) {
        if (!answerPostVoteRepository
                .existsByAnswerPostIdAndAuthorId(postId, user.id())) {
            throw new AccessDeniedException("추천한 답변이 아닙니다.");
        }
        answerPostVoteRepository.deleteByAnswerPostIdAndAuthorId(postId, user.id());
    }

    private void validatePostAuthorAndAdmin(AnswerPost answer, RequestUserInfo user) {
        if (!answer.getAuthor().getId().equals(user.id()) && !user.role().isAdmin()) {
            throw new AccessDeniedException("해당 답변의 작성자가 아닙니다.");
        }
    }
}
