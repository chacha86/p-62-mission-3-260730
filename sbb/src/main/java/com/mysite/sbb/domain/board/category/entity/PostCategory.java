package com.mysite.sbb.domain.board.category.entity;

import com.mysite.sbb.global.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class PostCategory extends BaseEntity {
    @Column(nullable = false, unique = true, length = 50)
    private String name;

    public PostCategory(String name) {
        this.name = name;
    }

    public void update(String name) {
        this.name = name;
    }
}
