package com.mysite.sbb.domain.qna.question.reply.dto;

import com.mysite.sbb.domain.qna.question.reply.entity.QuestionReply;
import com.mysite.sbb.global.config.CommonUtil;

import java.time.format.DateTimeFormatter;

public record QuestionReplyResponse(
        Integer id,
        String content,
        String authorEmail,
        String createdDate,
        String modifiedDate) {

    public static QuestionReplyResponse from(QuestionReply questionReply) {
        DateTimeFormatter formatter = CommonUtil.getDateTimeFormatter();
        return new QuestionReplyResponse(
                questionReply.getId(),
                questionReply.getContent(),
                questionReply.getAuthor().getEmail(),
                questionReply.getCreatedDate().format(formatter),
                questionReply.getModifiedDate().format(formatter)
        );
    }
}
