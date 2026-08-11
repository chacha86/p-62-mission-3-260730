package com.mysite.sbb.domain.qna.answer.content.service;

import com.mysite.sbb.domain.qna.answer.content.entity.Answer;
import com.mysite.sbb.domain.qna.answer.content.repository.AnswerRepository;
import com.mysite.sbb.domain.qna.question.content.entity.Question;
import com.mysite.sbb.domain.user.entity.SiteUser;
import com.mysite.sbb.global.exception.DataNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AnswerService {
    private final AnswerRepository answerRepository;

    @Transactional
    public Answer create(Question question, String content, SiteUser author) {
        Answer answer = new Answer(content, question, author);
        return this.answerRepository.save(answer);
    }

    public Answer getAnswer(Integer id) {
        return answerRepository.findById(id).orElseThrow(() ->
                new DataNotFoundException("answer를 찾을 수 없습니다."));
    }

    public Page<Answer> getList(int page, String keyword) {
        List<Sort.Order> sorts = new ArrayList<>();
        sorts.add(Sort.Order.desc("createDate"));
        Pageable pageable = PageRequest.of(page, 10, Sort.by(sorts));
        return answerRepository.findAllByKeyword(keyword, pageable);
    }

    @Transactional
    public void modify(Answer answer, String content) {
        answer.setContent(content);
        this.answerRepository.save(answer);
    }

    @Transactional
    public void delete(Answer answer) {
        this.answerRepository.delete(answer);
    }

    @Transactional
    public void vote(Answer answer, SiteUser siteUser) {
        answer.getVoters().add(siteUser);
        this.answerRepository.save(answer);
    }
}
