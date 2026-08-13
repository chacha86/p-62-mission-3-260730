package com.mysite.sbb.domain.board.qna.answer.post.entity;

import com.mysite.sbb.domain.board.qna.answer.post.constant.AnswerPostConstraint;
import com.mysite.sbb.domain.board.qna.question.post.entity.QuestionPost;
import com.mysite.sbb.domain.user.entity.SiteUser;
import com.mysite.sbb.global.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class AnswerPost extends BaseEntity {
    @Column(nullable = false, length = AnswerPostConstraint.CONTENT_MAX_LENGTH)
    private String content;

    @ManyToOne(optional = false, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private SiteUser author;

    @ManyToOne(optional = false,
            fetch = FetchType.LAZY,
            cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
    private QuestionPost questionPost;
}
