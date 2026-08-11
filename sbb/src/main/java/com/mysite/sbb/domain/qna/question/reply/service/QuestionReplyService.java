package com.mysite.sbb.domain.qna.question.reply.service;

import com.mysite.sbb.domain.qna.question.reply.dto.QuestionReplyRequest;
import com.mysite.sbb.domain.qna.question.reply.entity.QuestionReply;
import com.mysite.sbb.domain.qna.question.reply.repository.QuestionReplyRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class QuestionReplyService {
    private final QuestionReplyRepository questionReplyRepository;

    @Transactional
    public QuestionReply create(QuestionReplyRequest request) {
        QuestionReply questionReply = QuestionReply.builder()
                .content(request.content())
                .author(request.author())
                .question(request.question())
                .build();
        return questionReplyRepository.save(questionReply);
    }

    public QuestionReply get(Integer id) {
        return questionReplyRepository.findById(id).orElseThrow();
    }

    public List<QuestionReply> getList() {
        return questionReplyRepository.findAll();
    }

    @Transactional
    public QuestionReply modify(Integer id, QuestionReplyRequest request) {
        QuestionReply questionReply = get(id);
        questionReply.modify(request.content());
        return questionReplyRepository.save(questionReply);
    }

    @Transactional
    public void delete(Integer id) {
        questionReplyRepository.delete(get(id));
    }
}
