package com.mysite.sbb.domain.qna.answer.reply.dto;

import com.mysite.sbb.domain.qna.answer.reply.entity.AnswerReply;
import com.mysite.sbb.global.config.CommonUtil;

import java.time.format.DateTimeFormatter;

public record AnswerReplyResponse(
        Integer id,
        String content,
        String authorEmail,
        String createdDate,
        String modifiedDate) {

    public static AnswerReplyResponse from(AnswerReply answerReply) {
        DateTimeFormatter formatter = CommonUtil.getDateTimeFormatter();
        return new AnswerReplyResponse(
                answerReply.getId(),
                answerReply.getContent(),
                answerReply.getAuthor().getEmail(),
                answerReply.getCreatedDate().format(formatter),
                answerReply.getModifiedDate().format(formatter)
        );
    }
}
