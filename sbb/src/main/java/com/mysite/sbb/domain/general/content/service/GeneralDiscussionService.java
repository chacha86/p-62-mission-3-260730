package com.mysite.sbb.domain.general.content.service;

import com.mysite.sbb.domain.general.content.dto.GeneralDiscussionRequest;
import com.mysite.sbb.domain.general.content.entity.GeneralDiscussion;
import com.mysite.sbb.domain.general.content.repository.GeneralDiscussionRepository;
import com.mysite.sbb.domain.general.reply.dto.GeneralDiscussionReplyRequest;
import com.mysite.sbb.domain.general.reply.entity.GeneralDiscussionReply;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GeneralDiscussionService {
    private final GeneralDiscussionRepository repository;

    @Transactional
    public GeneralDiscussion createDiscussion(GeneralDiscussionRequest request) {
        GeneralDiscussion discussion = new GeneralDiscussion(
                request.subject(),
                request.content(),
                request.author()
        );
        return repository.save(discussion);
    }

    public GeneralDiscussion getDiscussion(Long id) {
        return repository.findById(id).orElseThrow();
    }

    public List<GeneralDiscussion> getAllDiscussions() {
        return repository.findAll();
    }

    @Transactional
    public GeneralDiscussion updateDiscussion(Long id,
                                              GeneralDiscussionRequest request) {
        GeneralDiscussion discussion = getDiscussion(id);
        discussion.modify(
                request.subject(),
                request.content()
        );
        return repository.save(discussion);
    }

    @Transactional
    public void deleteDiscussion(Long id) {
        GeneralDiscussion discussion = getDiscussion(id);
        repository.delete(discussion);
    }

    @Transactional
    public GeneralDiscussionReply addReply(Long contentId,
                                           GeneralDiscussionReplyRequest request) {
        GeneralDiscussion discussion = getDiscussion(contentId);
        return discussion.addReply(request.content());
    }

    public GeneralDiscussionReply getRelay(Long contentId, Long replyId) {
        return getDiscussion(contentId).getReply(replyId);
    }

    public List<GeneralDiscussionReply> getRepliesByContentId(Long contentId) {
        return getDiscussion(contentId).getReplies();
    }

    @Transactional
    public GeneralDiscussionReply updateReply(Long contentId, Long replyId,
                                              GeneralDiscussionReplyRequest request) {
        GeneralDiscussion discussion = getDiscussion(contentId);
        GeneralDiscussionReply reply = discussion.getReply(replyId);
        reply.modify(request.content());
        return reply;
    }

    @Transactional
    public void deleteReply(Long contentId, Long replyId) {
        GeneralDiscussion discussion = getDiscussion(contentId);
        discussion.deleteReply(replyId);
    }
}
