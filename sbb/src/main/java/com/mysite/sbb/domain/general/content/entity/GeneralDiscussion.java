package com.mysite.sbb.domain.general.content.entity;

import com.mysite.sbb.domain.general.reply.entity.GeneralDiscussionReply;
import com.mysite.sbb.domain.user.entity.SiteUser;
import com.mysite.sbb.global.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Getter
@NoArgsConstructor
public class GeneralDiscussion extends BaseEntity {
    @Column(nullable = false, length = 200)
    private String subject;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    @ManyToOne(optional = false)
    private SiteUser author;

    @ManyToMany
    private final Set<SiteUser> voters = new HashSet<>();

    @OneToMany(mappedBy = "generalDiscussion",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private final List<GeneralDiscussionReply> replies = new ArrayList<>();

    public GeneralDiscussion(String subject, String content, SiteUser author) {
        this.subject = subject;
        this.content = content;
        this.author = author;
    }

    public GeneralDiscussionReply addReply(String content) {
        GeneralDiscussionReply reply =
                new GeneralDiscussionReply(content, this);
        this.replies.add(reply);
        return reply;
    }

    public void vote(SiteUser siteUser) {
        this.voters.add(siteUser);
    }

    public void modify(String subject, String content) {
        this.subject = subject;
        this.content = content;
    }

    public GeneralDiscussionReply getReply(Long replyId) {
        return replies.stream()
                .filter(reply -> reply.getId().equals(replyId))
                .findFirst()
                .orElseThrow();
    }

    public void deleteReply(Long replyId) {
        replies.removeIf(reply -> reply.getId().equals(replyId));
    }
}
