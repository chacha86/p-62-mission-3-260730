package com.mysite.sbb.comment.service;

import com.mysite.sbb.DataNotFoundException;
import com.mysite.sbb.answer.entity.Answer;
import com.mysite.sbb.comment.entity.Comment;
import com.mysite.sbb.comment.repository.CommentRepository;
import com.mysite.sbb.question.entity.Question;
import com.mysite.sbb.user.entity.SiteUser;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;

    public Comment create(Question question, SiteUser siteUser, String content) {

        Comment comment = new Comment();
        comment.setContent(content);
        comment.setCreateDate(LocalDateTime.now());
        comment.setQuestion(question);
        comment.setAuthor(siteUser);
        return this.commentRepository.save(comment);

    }

    public Comment create(Answer answer, SiteUser author, String content) {

        Comment comment = new Comment();
        comment.setContent(content);
        comment.setCreateDate(LocalDateTime.now());
        comment.setAnswer(answer);
        comment.setAuthor(author);
        return this.commentRepository.save(comment);
    }

    public Comment getComment(Integer id) {
        return this.commentRepository.findById(id)
                .orElseThrow(() -> new DataNotFoundException("comment not foun"));
    }

    public void modify(Comment comment, String content){

        comment.setContent(content);
        comment.setModifyDate(LocalDateTime.now());
        this.commentRepository.save(comment);

        }

    public void delete(Comment comment){
        this.commentRepository.delete(comment);
    }

}
