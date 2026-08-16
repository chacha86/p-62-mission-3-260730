package com.mysite.sbb.domain.board.qna.answer.post.entity;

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
        name = "answer_post_vote",
        uniqueConstraints = @UniqueConstraint(
                name = "answer_post_vote_answer_post_id_author_id_key",
                columnNames = {"answer_post_id", "author_id"}
        )
)
@NoArgsConstructor
@AllArgsConstructor
public class AnswerPostVote extends BaseEntity {
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "answer_post_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private AnswerPost answerPost;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "author_id", nullable = false)
    private SiteUser author;
}
