package com.mysite.sbb.domain.general.reply.entity;

import com.mysite.sbb.domain.general.content.entity.GeneralDiscussion;
import com.mysite.sbb.domain.user.entity.SiteUser;
import com.mysite.sbb.global.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Getter
@Entity
@NoArgsConstructor
public class GeneralDiscussionReply extends BaseEntity {

    @Column(nullable = false, length = 2000)
    private String content;

    @ManyToOne(optional = false)
    private SiteUser author;

    @ManyToMany
    private Set<SiteUser> voters;

    @ManyToOne(optional = false)
    private GeneralDiscussion generalDiscussion;

    public GeneralDiscussionReply(String content, GeneralDiscussion generalDiscussion) {
        this.content = content;
        this.author = generalDiscussion.getAuthor();
        this.voters = new HashSet<>();
        this.generalDiscussion = generalDiscussion;
    }

    public GeneralDiscussionReply(String content, GeneralDiscussion generalDiscussion,
                                  Set<SiteUser> voters) {
        this.content = content;
        this.author = generalDiscussion.getAuthor();
        this.voters = voters;
        this.generalDiscussion = generalDiscussion;
    }

    public void vote(SiteUser siteUser) {
        this.voters.add(siteUser);
    }

    public void modify(String content) {
        this.content = content;
    }
}
