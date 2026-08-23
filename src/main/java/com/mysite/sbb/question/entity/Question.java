package com.mysite.sbb.question.entity;

import com.mysite.sbb.answer.entity.Answer;
import com.mysite.sbb.category.entity.Category;
import com.mysite.sbb.comment.entity.Comment;
import com.mysite.sbb.user.entity.SiteUser;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;


@Getter
@Setter
@Entity
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 200)
    private String subject;

    @Column (columnDefinition = "Text")
    private String content;

    private LocalDateTime createDate;

    private LocalDateTime modifyDate;


    @OneToMany(mappedBy = "question", cascade = CascadeType.REMOVE)
    //SBB도 질문을 삭제하면 그에 달린 답변들도 모두 삭제
    private List<Answer> answerList;

    @ManyToOne
    private SiteUser author;

    @ManyToMany
    Set<SiteUser> voter;

    //조회수 기능
    @Column
    private Integer viewCount = 0;

    @OneToMany(mappedBy = "question", cascade = CascadeType.REMOVE)
    private  List<Comment> commentList;

    @ManyToOne
    private Category category;


}
