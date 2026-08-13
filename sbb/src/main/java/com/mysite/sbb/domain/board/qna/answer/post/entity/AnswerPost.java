package com.mysite.sbb.domain.board.qna.answer.post.entity;

import com.mysite.sbb.domain.board.qna.answer.post.constant.AnswerPostConstraint;
import com.mysite.sbb.domain.board.qna.question.post.entity.QuestionPost;
import com.mysite.sbb.global.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Getter
@Entity
@EntityListeners(AuditingEntityListener.class)
@NoArgsConstructor
public class AnswerPost extends BaseEntity {
    @Column(nullable = false, length = AnswerPostConstraint.CONTENT_MAX_LENGTH)
    private String content;

    @CreatedBy
    @Column(nullable = false, updatable = false)
    private Long authorId;

    @ManyToOne(optional = false,
            fetch = FetchType.LAZY,
            cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
    @JoinColumn(name = "question_post_id")
    private QuestionPost questionPost;

    public AnswerPost(String content, QuestionPost question) {
        this.content = content;
        this.questionPost = question;
    }

    public void update(String content) {
        this.content = content;
    }
}
