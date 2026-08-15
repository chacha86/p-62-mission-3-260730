package com.mysite.sbb.domain.board.qna.question.post.entity;

import com.mysite.sbb.domain.board.category.entity.PostCategory;
import com.mysite.sbb.domain.board.qna.question.post.constant.QuestionPostConstraint;
import com.mysite.sbb.global.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Getter
@Entity
@EntityListeners(AuditingEntityListener.class)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class QuestionPost extends BaseEntity {
    @Column(nullable = false, length = QuestionPostConstraint.TITLE_MAX_LENGTH)
    private String title;

    @Column(nullable = false, length = QuestionPostConstraint.CONTENT_MAX_LENGTH)
    private String content;

    @CreatedBy
    @Column(nullable = false, updatable = false)
    private Long authorId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private PostCategory category;

    @Column(nullable = false, columnDefinition = "int default 0")
    private Integer viewCount = 0;

    @Builder
    public QuestionPost(String title, String content, PostCategory category) {
        this.title = title;
        this.content = content;
        this.category = category;
    }

    public void increaseViewCount() {
        this.viewCount++;
    }

    public void update(String title, String content, PostCategory category) {
        this.title = title;
        this.content = content;
        this.category = category;
    }
}
