package com.mysite.sbb.domain.board.qna.question.post.entity;

import com.mysite.sbb.domain.board.qna.answer.post.entity.AnswerPost;
import com.mysite.sbb.domain.board.qna.question.post.constant.QuestionPostConstraint;
import com.mysite.sbb.global.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.util.ArrayList;
import java.util.List;

@Getter
@Entity
@EntityListeners(AuditingEntityListener.class)
@NoArgsConstructor
public class QuestionPost extends BaseEntity {
    @Column(nullable = false, length = QuestionPostConstraint.TITLE_MAX_LENGTH)
    private String title;

    @Column(nullable = false, length = QuestionPostConstraint.CONTENT_MAX_LENGTH)
    private String content;

    @CreatedBy
    @Column(nullable = false, updatable = false)
    private String author;

    @OneToMany(mappedBy = "questionPost",
            cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
    private final List<AnswerPost> answerPosts = new ArrayList<>();

    public QuestionPost(String title, String content) {
        this.title = title;
        this.content = content;
    }

    public void update(String title, String content) {
        this.title = title;
        this.content = content;
    }
}
