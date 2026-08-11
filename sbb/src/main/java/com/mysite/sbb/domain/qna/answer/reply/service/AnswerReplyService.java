package com.mysite.sbb.domain.qna.answer.reply.service;

import com.mysite.sbb.domain.qna.answer.reply.dto.AnswerReplyRequest;
import com.mysite.sbb.domain.qna.answer.reply.entity.AnswerReply;
import com.mysite.sbb.domain.qna.answer.reply.repository.AnswerReplyRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AnswerReplyService {
    private final AnswerReplyRepository answerReplyRepository;

    @Transactional
    public AnswerReply create(AnswerReplyRequest request) {
        AnswerReply answerReply = AnswerReply.builder()
                .content(request.content())
                .author(request.author())
                .answer(request.answer())
                .build();
        return answerReplyRepository.save(answerReply);
    }

    public AnswerReply get(Integer id) {
        return answerReplyRepository.findById(id).orElseThrow();
    }

    public List<AnswerReply> getList() {
        return answerReplyRepository.findAll();
    }

    @Transactional
    public AnswerReply modify(Integer id, AnswerReplyRequest request) {
        AnswerReply answerReply = get(id);
        answerReply.modify(request.content());
        return answerReplyRepository.save(answerReply);
    }

    @Transactional
    public void delete(Integer id) {
        answerReplyRepository.delete(get(id));
    }
}
