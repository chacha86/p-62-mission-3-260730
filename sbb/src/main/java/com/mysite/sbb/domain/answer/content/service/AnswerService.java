package com.mysite.sbb.domain.answer.content.service;

import com.mysite.sbb.global.exception.DataNotFoundException;
import com.mysite.sbb.domain.answer.content.entity.Answer;
import com.mysite.sbb.domain.answer.content.repository.AnswerRepository;
import com.mysite.sbb.domain.question.content.entity.Question;
import com.mysite.sbb.domain.user.entity.SiteUser;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
