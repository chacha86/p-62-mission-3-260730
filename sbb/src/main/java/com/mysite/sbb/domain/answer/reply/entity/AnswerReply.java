package com.mysite.sbb.domain.answer.reply.entity;

import com.mysite.sbb.domain.answer.content.entity.Answer;
import com.mysite.sbb.domain.user.entity.SiteUser;
import com.mysite.sbb.global.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
@Entity
public class AnswerReply extends BaseEntity {
    @Column(length = 200)
    private String content;

    @ManyToOne
    private SiteUser author;

    @ManyToMany
    private Set<SiteUser> voters;

    @ManyToOne
    private Answer answer;
}
