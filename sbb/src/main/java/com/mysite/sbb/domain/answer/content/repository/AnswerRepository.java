package com.mysite.sbb.domain.answer.content.repository;

import com.mysite.sbb.domain.answer.content.entity.Answer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnswerRepository extends JpaRepository<Answer, Integer> {
}
