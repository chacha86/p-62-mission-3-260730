package com.mysite.sbb.category.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true)
    private String name; // 예: qna, free, lecture

    private String title; // 예: 질문답변, 자유게시판, 강좌
}