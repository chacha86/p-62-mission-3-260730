package com.mysite.sbb.domain.qna.question.content.entity;

import com.mysite.sbb.domain.qna.answer.content.entity.Answer;
import com.mysite.sbb.domain.qna.question.reply.entity.QuestionReply;
import com.mysite.sbb.domain.user.entity.SiteUser;
import com.mysite.sbb.global.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Getter
@Setter
@Entity
public class Question extends BaseEntity {
    @Column(length = 200)
    private String subject;

    @Column(columnDefinition = "TEXT")
    private String content;

    @OneToMany(mappedBy = "question",
                cascade = CascadeType.ALL,
                orphanRemoval = true)
    private List<Answer> answers = new ArrayList<>();

    @ManyToOne
    private SiteUser author;

    @ManyToMany
    Set<SiteUser> voters;

    @OneToMany(mappedBy = "question",
                cascade = CascadeType.ALL,
                orphanRemoval = true)
    private List<QuestionReply> questionReplies = new ArrayList<>();

    public Question() {}

    public Question(String subject, String content, SiteUser author) {
        this.subject = subject;
        this.content = content;
        this.author = author;
    }

    public void modify(String subject, String content) {
        this.subject = subject;
        this.content = content;
    }
}
