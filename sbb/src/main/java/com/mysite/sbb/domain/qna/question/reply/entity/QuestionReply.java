package com.mysite.sbb.domain.qna.question.reply.entity;

import com.mysite.sbb.domain.qna.question.content.entity.Question;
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
public class QuestionReply extends BaseEntity {
    @Column(nullable = false, length = 200)
    private String content;

    @ManyToOne(optional = false)
    private SiteUser author;

    @ManyToMany
    private final Set<SiteUser> voters = new HashSet<>();

    @ManyToOne(optional = false)
    private Question question;

    public QuestionReply() {}

    @Builder
    public QuestionReply(String content, SiteUser author, Question question) {
        this.content = content;
        this.author = author;
        this.question = question;
    }

    public void modify(String content) {
        this.content = content;
    }
}
