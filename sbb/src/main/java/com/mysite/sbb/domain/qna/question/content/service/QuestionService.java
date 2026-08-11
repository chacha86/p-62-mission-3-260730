package com.mysite.sbb.domain.qna.question.content.service;

import com.mysite.sbb.global.exception.DataNotFoundException;
import com.mysite.sbb.domain.qna.answer.content.entity.Answer;
import com.mysite.sbb.domain.qna.question.content.entity.Question;
import com.mysite.sbb.domain.qna.question.content.repository.QuestionRepository;
import com.mysite.sbb.domain.user.entity.SiteUser;
import jakarta.persistence.criteria.*;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.Serial;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class QuestionService {
    private final QuestionRepository questionRepository;

    public Page<Question> getList(int page, String keyword) {
        List<Sort.Order> sorts = new ArrayList<>();
        sorts.add(Sort.Order.desc("createdDate"));
        Pageable pageable = PageRequest.of(page, 10, Sort.by(sorts));
        return questionRepository.findAllByKeyword(keyword, pageable);
    }

    public Question getQuestion(Integer id) {
        return questionRepository.findById(id).orElseThrow(() ->
                new DataNotFoundException("question not found"));
    }

    @Transactional
    public Question create(String subject, String content, SiteUser author) {
        Question q = new Question(subject, content, author);
        return questionRepository.save(q);
    }

    @Transactional
    public Question modify(Question question, String subject, String content) {
        question.modify(subject, content);
        return questionRepository.save(question);
    }

    @Transactional
    public void delete(Question question) {
        questionRepository.delete(question);
    }

    @Transactional
    public void vote(Question question, SiteUser siteUser) {
        question.getVoters().add(siteUser);
        questionRepository.save(question);
    }

    private Specification<Question> search(String keyword) {
        return new Specification<>() {
            @Serial
            private static final long serialVersionUID = 1L;
            @Override
            public @Nullable Predicate toPredicate(@NonNull Root<Question> root,
                                                   @NonNull CriteriaQuery<?> query,
                                                   @NonNull CriteriaBuilder cb) {
                query.distinct(true);
                Join<Question, SiteUser> u1 =
                        root.join("author", JoinType.LEFT);
                Join<Question, Answer> a =
                        root.join("answers", JoinType.LEFT);
                Join<Answer, SiteUser> u2 =
                        a.join("author", JoinType.LEFT);
                return cb.or(cb.like(root.get("subject"), "%" + keyword + "%"),
                        cb.like(root.get("content"), "%" + keyword + "%"),
                        cb.like(u1.get("username"), "%" + keyword + "%"),
                        cb.like(a.get("content"), "%" + keyword + "%"),
                        cb.like(u2.get("username"), "%" + keyword + "%"));
            }
        };
    }
}
