package com.mysite.sbb.domain.answer.reply.service;

import com.mysite.sbb.domain.answer.reply.dto.AnswerReplyRequest;
import com.mysite.sbb.domain.answer.reply.entity.AnswerReply;
import com.mysite.sbb.domain.answer.reply.repository.AnswerReplyRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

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

    @Transactional
    public AnswerReply modify(AnswerReply answerReply, AnswerReplyRequest request) {
        answerReply.modify(request.content());
        return answerReplyRepository.save(answerReply);
    }

    @Transactional
    public void delete(AnswerReply answerReply) {
        answerReplyRepository.delete(answerReply);
    }
}
