package com.mysite.sbb.comment.repository;

import com.mysite.sbb.comment.entity.Comment;
import com.mysite.sbb.user.entity.SiteUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Integer> {

    List<Comment> findByAuthorOrderByCreateDateDesc(SiteUser author);
}
