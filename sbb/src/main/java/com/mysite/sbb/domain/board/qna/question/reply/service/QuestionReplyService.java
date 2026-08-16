package com.mysite.sbb.domain.board.qna.question.reply.service;

import com.mysite.sbb.domain.board.qna.question.post.entity.QuestionPost;
import com.mysite.sbb.domain.board.qna.question.post.repository.QuestionPostRepository;
import com.mysite.sbb.domain.board.qna.question.reply.dto.request.QuestionReplyRequest;
import com.mysite.sbb.domain.board.qna.question.reply.entity.QuestionReply;
import com.mysite.sbb.domain.board.qna.question.reply.repository.QuestionReplyRepository;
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
public class QuestionReplyService {
    private final QuestionReplyRepository replyRepository;
    private final QuestionPostRepository postRepository;
    private final com.mysite.sbb.domain.user.repository.SiteUserRepository siteUserRepository;

    public Page<QuestionReply> findAll(Long questionId, Pageable pageable) {
        return replyRepository.findAllByQuestionPostId(questionId, pageable);
    }

    public QuestionReply findById(Long replyId) {
        return replyRepository.findById(replyId).orElseThrow(() ->
                new EntityNotFoundException("댓글을 찾을 수 없습니다."));
    }

    @Transactional
    public QuestionReply createParentReplyByPost(
            Long questionId, QuestionReplyRequest request, Long userId) {
        SiteUser user = siteUserRepository.getReferenceById(userId);
        QuestionReply reply = QuestionReply.builder()
                .content(request.content())
                .questionPost(findPostByQuestionPostId(questionId))
                .author(user)
                .build();
        return replyRepository.save(reply);
    }

    @Transactional
    public QuestionReply createParentReplyByPost(
            Long questionId, QuestionReplyRequest request, SiteUser user) {
        QuestionReply reply = QuestionReply.builder()
                .content(request.content())
                .questionPost(findPostByQuestionPostId(questionId))
                .author(user)
                .build();
        return replyRepository.save(reply);
    }

    @Transactional
    public QuestionReply createChildReplyByParent(
            Long replyId, QuestionReplyRequest request, Long userId) {
        SiteUser user = siteUserRepository.getReferenceById(userId);
        QuestionReply parentReply = findById(replyId);
        QuestionReply reply = QuestionReply.builder()
                .content(request.content())
                .questionPost(parentReply.getQuestionPost())
                .author(user)
                .parent(parentReply)
                .build();
        return replyRepository.save(reply);
    }

    @Transactional
    public QuestionReply createChildReplyByParent(
            Long replyId, QuestionReplyRequest request, SiteUser user) {
        QuestionReply parentReply = findById(replyId);
        QuestionReply reply = QuestionReply.builder()
                .content(request.content())
                .questionPost(parentReply.getQuestionPost())
                .author(user)
                .parent(parentReply)
                .build();
        return replyRepository.save(reply);
    }

    @Transactional
    public QuestionReply updateReplyByPost(
            Long replyId, QuestionReplyRequest request, RequestUserInfo user) {
        validateReplyOwner(findById(replyId), user);
        QuestionReply reply = findById(replyId);
        reply.updateContent(request.content());
        return replyRepository.save(reply);
    }

    @Transactional
    public QuestionReply shallowDeleteReply(Long replyId, RequestUserInfo user) {
        QuestionReply reply = findById(replyId);
        validateReplyOwner(reply, user);
        reply.shallowDelete();
        replyRepository.flush();
        return reply;
    }

    @Transactional
    public void deepDeleteReply(Long replyId, RequestUserInfo user) {
        QuestionReply reply = findById(replyId);
        validateReplyOwner(reply, user);
        replyRepository.delete(reply);
    }

    private void validateReplyOwner(QuestionReply reply, RequestUserInfo user) {
        if (!reply.getAuthor().getId().equals(user.id()) && !user.role().isAdmin()) {
            throw new AccessDeniedException("수정 권한이 없습니다.");
        }
    }

    private QuestionPost findPostByQuestionPostId(Long questionPostId) {
        return postRepository.findById(questionPostId).orElseThrow(() ->
                new EntityNotFoundException("질문을 찾을 수 없습니다."));
    }

}
