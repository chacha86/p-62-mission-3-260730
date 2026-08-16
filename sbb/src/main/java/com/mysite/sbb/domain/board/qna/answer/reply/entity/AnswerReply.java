package com.mysite.sbb.domain.board.qna.answer.reply.entity;

import com.mysite.sbb.domain.board.qna.answer.post.entity.AnswerPost;
import com.mysite.sbb.domain.user.entity.SiteUser;
import com.mysite.sbb.global.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.util.ArrayList;
import java.util.List;

@Getter
@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class AnswerReply extends BaseEntity {

    @Column(nullable = false)
    private String content;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "answer_post_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private AnswerPost answerPost;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id", nullable = false)
    private SiteUser author;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    private AnswerReply parent;

    @OneToMany(mappedBy = "parent", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AnswerReply> children = new ArrayList<>();

    private boolean isDeleted = false;

    public void updateContent(String content) {
        this.content = content;
    }

    public void shallowDelete() {
        this.isDeleted = true;
        if (!children.isEmpty()) {
            children.forEach(AnswerReply::shallowDelete);
        }
    }
}
