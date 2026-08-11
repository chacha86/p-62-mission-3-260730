package com.mysite.sbb.domain.qna.answer.reply.entity;

import com.mysite.sbb.domain.qna.answer.content.entity.Answer;
import com.mysite.sbb.domain.user.entity.SiteUser;
import com.mysite.sbb.global.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import lombok.Builder;
import lombok.Getter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Entity
public class AnswerReply extends BaseEntity {
    @Column(length = 200)
    private String content;

    @ManyToOne
    private SiteUser author;

    @ManyToMany
    private final Set<SiteUser> voters = new HashSet<>();

    @ManyToOne(optional = false)
    private Answer answer;

    public AnswerReply() {}

    @Builder
    public AnswerReply(String content, SiteUser author, Answer answer) {
        this.content = content;
        this.author = author;
        this.answer = answer;
    }

    public void modify(String content) {
        this.content = content;
    }
}
