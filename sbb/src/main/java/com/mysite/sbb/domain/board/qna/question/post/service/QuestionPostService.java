package com.mysite.sbb.domain.board.qna.question.post.service;

import com.mysite.sbb.domain.board.qna.question.post.dto.request.CreateQuestionPostRequest;
import com.mysite.sbb.domain.board.qna.question.post.dto.request.UpdateQuestionPostRequest;
import com.mysite.sbb.domain.board.qna.question.post.entity.QuestionPost;
import com.mysite.sbb.domain.board.qna.question.post.entity.QuestionPostVote;
import com.mysite.sbb.domain.board.qna.question.post.repository.QuestionPostRepository;
import com.mysite.sbb.domain.board.qna.question.post.repository.QuestionPostVoteRepository;
import com.mysite.sbb.domain.user.entity.SiteUser;
import com.mysite.sbb.domain.user.repository.SiteUserRepository;
import com.mysite.sbb.global.dto.RequestUserInfo;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class QuestionPostService {
    private final QuestionPostRepository postRepository;
    private final QuestionPostVoteRepository voteRepository;
    private final SiteUserRepository siteUserRepository;

    @Transactional
    public QuestionPost createPost(CreateQuestionPostRequest request, Long userId) {
        SiteUser siteUser = siteUserRepository.getReferenceById(userId);
        return postRepository.save(request.toEntity(siteUser));
    }

    @Transactional
    public QuestionPost createPost(CreateQuestionPostRequest request, SiteUser siteUser) {
        return postRepository.save(request.toEntity(siteUser));
    }

    public QuestionPost findById(Long id) {
        return postRepository.findById(id).orElseThrow(() ->
                new EntityNotFoundException("해당 질문글이 존재하지 않습니다."));
    }

    public Page<QuestionPost> findAllWithPaging(Pageable pageable) {
        return postRepository.findAll(pageable);
    }

    @Transactional
    public QuestionPost increaseAndUpdateViewCount(Long id) {
        QuestionPost post = findById(id);
        post.increaseViewCount();
        return postRepository.save(post);
    }

    @Transactional
    public QuestionPost updatePost(Long id,
                                   UpdateQuestionPostRequest request,
                                   RequestUserInfo user) {
        QuestionPost post = findById(id);
        validatePostAuthorOrAdmin(post, user);
        post.update(request.title(), request.content(), request.category());
        return postRepository.save(post);
    }

    @Transactional
    public void deletePost(Long id, RequestUserInfo user) {
        validatePostAuthorOrAdmin(findById(id), user);
        postRepository.deleteById(id);
    }

    @Transactional
    public QuestionPostVote addVote(Long postId, Long userId) {
        if (voteRepository.existsByQuestionPostIdAndAuthorId(postId, userId)) {
            throw new DuplicateKeyException("이미 추천한 글입니다.");
        }
        SiteUser author = siteUserRepository.getReferenceById(userId);
        return voteRepository.save(new QuestionPostVote(findById(postId), author));
    }

    @Transactional
    public QuestionPostVote addVote(Long postId, SiteUser author) {
        if (voteRepository.existsByQuestionPostIdAndAuthorId(postId, author.getId())) {
            throw new DuplicateKeyException("이미 추천한 글입니다.");
        }
        return voteRepository.save(new QuestionPostVote(findById(postId), author));
    }

    public long getVoteCount(Long postId) {
        return voteRepository.countByQuestionPostId(postId);
    }

    @Transactional
    public void deleteVote(Long postId, RequestUserInfo user) {
        if (!voteRepository.existsByQuestionPostIdAndAuthorId(postId, user.id())) {
            throw new EntityNotFoundException("해당 추천글이 존재하지 않습니다.");
        }
        voteRepository.deleteByQuestionPostIdAndAuthorId(postId, user.id());
    }

    private void validatePostAuthorOrAdmin(QuestionPost post, RequestUserInfo user) {
        if (!post.getAuthor().getId().equals(user.id()) && !user.role().isAdmin()) {
            throw new AccessDeniedException("수정 권한이 없습니다.");
        }
    }

}
