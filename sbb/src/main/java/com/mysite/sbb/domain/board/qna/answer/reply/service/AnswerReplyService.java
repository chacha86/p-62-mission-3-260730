package com.mysite.sbb.domain.board.qna.answer.reply.service;

import com.mysite.sbb.domain.board.qna.answer.post.entity.AnswerPost;
import com.mysite.sbb.domain.board.qna.answer.post.repository.AnswerPostRepository;
import com.mysite.sbb.domain.board.qna.answer.reply.dto.request.AnswerReplyRequest;
import com.mysite.sbb.domain.board.qna.answer.reply.entity.AnswerReply;
import com.mysite.sbb.domain.board.qna.answer.reply.repository.AnswerReplyRepository;
import com.mysite.sbb.domain.user.entity.SiteUser;
import com.mysite.sbb.global.dto.RequestUserInfo;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AnswerReplyService {
    private final AnswerReplyRepository replyRepository;
    private final AnswerPostRepository postRepository;
    private final com.mysite.sbb.domain.user.repository.SiteUserRepository siteUserRepository;

    public List<AnswerReply> findAll(Long postId) {
        return replyRepository.findAllByAnswerPostId(postId);
    }

    public AnswerReply findById(Long replyId) {
        return replyRepository.findById(replyId).orElseThrow(() ->
                new EntityNotFoundException("댓글을 찾을 수 없습니다."));
    }

    @Transactional
    public AnswerReply createParentReplyByPost(
            Long postId, AnswerReplyRequest request, Long userId) {
        SiteUser user = siteUserRepository.getReferenceById(userId);
        AnswerPost post = findPostById(postId);
        AnswerReply reply = AnswerReply.builder()
                .content(request.content())
                .answerPost(post)
                .author(user)
                .build();
        return replyRepository.save(reply);
    }

    @Transactional
    public AnswerReply createParentReplyByPost(
            Long postId, AnswerReplyRequest request, SiteUser user) {
        AnswerPost post = findPostById(postId);
        AnswerReply reply = AnswerReply.builder()
                .content(request.content())
                .answerPost(post)
                .author(user)
                .build();
        return replyRepository.save(reply);
    }

    @Transactional
    public AnswerReply createChildReplyByParent(
            Long replyId, AnswerReplyRequest request, Long userId) {
        SiteUser user = siteUserRepository.getReferenceById(userId);
        AnswerReply parent = findById(replyId);
        AnswerReply reply = AnswerReply.builder()
                .content(request.content())
                .parent(parent)
                .author(user)
                .build();
        return replyRepository.save(reply);
    }

    @Transactional
    public AnswerReply createChildReplyByParent(
            Long replyId, AnswerReplyRequest request, SiteUser user) {
        AnswerReply parent = findById(replyId);
        AnswerReply reply = AnswerReply.builder()
                .content(request.content())
                .parent(parent)
                .author(user)
                .build();
        return replyRepository.save(reply);
    }

    @Transactional
    public AnswerReply updateReply(
            Long replyId, AnswerReplyRequest request, RequestUserInfo user) {
        AnswerReply reply = findById(replyId);
        validateReplyOwner(reply, user);
        reply.updateContent(request.content());
        return replyRepository.save(reply);
    }

    @Transactional
    public AnswerReply shallowDeleteReply(Long replyId, RequestUserInfo user) {
        AnswerReply reply = findById(replyId);
        validateReplyOwner(reply, user);
        reply.shallowDelete();
        replyRepository.flush();
        return reply;
    }

    @Transactional
    public void deepDeleteReply(Long replyId, RequestUserInfo user) {
        AnswerReply reply = findById(replyId);
        validateReplyOwner(reply, user);
        replyRepository.delete(reply);
    }

    private void validateReplyOwner(AnswerReply reply, RequestUserInfo user) {
        if (!reply.getAuthor().getId().equals(user.id()) && !user.role().isAdmin()) {
            throw new AccessDeniedException("작성자만 삭제할 수 있습니다.");
        }
    }

    private AnswerPost findPostById(Long postId) {
        return postRepository.findById(postId).orElseThrow(
                () -> new EntityNotFoundException("답변 게시물을 찾을 수 없습니다."));
    }
}
