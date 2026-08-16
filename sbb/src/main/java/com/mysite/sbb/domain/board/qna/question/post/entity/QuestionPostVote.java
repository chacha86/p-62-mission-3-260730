package com.mysite.sbb.domain.board.qna.question.post.entity;

import com.mysite.sbb.domain.user.entity.SiteUser;
import com.mysite.sbb.global.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Getter
@Entity
@Table(
        name = "question_post_vote",
        uniqueConstraints = @UniqueConstraint(
                name = "question_post_vote_question_post_id_author_id_key",
                columnNames = {"question_post_id", "author_id"}
        )
)
@NoArgsConstructor
@AllArgsConstructor
public class QuestionPostVote extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "question_post_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private QuestionPost questionPost;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "author_id", nullable = false)
    private SiteUser author;
}
