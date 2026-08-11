package com.mysite.sbb.domain.qna.answer.content.entity;

import com.mysite.sbb.domain.qna.answer.reply.entity.AnswerReply;
import com.mysite.sbb.domain.qna.question.content.entity.Question;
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
public class Answer extends BaseEntity {
    @Column(columnDefinition = "TEXT")
    private String content;

    @ManyToOne
    private Question question;

    @ManyToOne
    private SiteUser author;

    @ManyToMany
    Set<SiteUser> voters;

    @OneToMany(mappedBy = "answer",
                cascade = CascadeType.ALL,
                orphanRemoval = true)
    private List<AnswerReply> answerReplies = new ArrayList<>();

    public Answer() {}

    public Answer(String content, Question question, SiteUser author) {
        this.content = content;
        this.question = question;
        this.author = author;
    }
}
