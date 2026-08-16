package com.mysite.sbb.domain.board.qna.answer.post.entity;

import com.mysite.sbb.domain.board.qna.answer.post.constant.AnswerPostConstraint;
import com.mysite.sbb.domain.board.qna.question.post.entity.QuestionPost;
import com.mysite.sbb.domain.user.entity.SiteUser;
import com.mysite.sbb.global.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Getter
@Entity
@EntityListeners(AuditingEntityListener.class)
@NoArgsConstructor
public class AnswerPost extends BaseEntity {
    @Column(nullable = false, length = AnswerPostConstraint.CONTENT_MAX_LENGTH)
    private String content;

    @ManyToOne
    @JoinColumn(name = "author_id", nullable = false, updatable = false)
    private SiteUser author;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "question_post_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private QuestionPost questionPost;

    @Builder
    public AnswerPost(String content, QuestionPost question, SiteUser author) {
        this.content = content;
        this.questionPost = question;
        this.author = author;
    }

    public void update(String content) {
        this.content = content;
    }
}
