package com.mysite.sbb.domain.general.reply.dto;

import com.mysite.sbb.domain.general.reply.entity.GeneralDiscussionReply;
import com.mysite.sbb.global.config.CommonUtil;

import java.time.format.DateTimeFormatter;

public record GeneralDiscussionReplyResponse(
        Long id,
        String content,
        String createdDate,
        String modifiedDate,
        String authorUsername,
        String authorEmail
) {
    public static GeneralDiscussionReplyResponse from(GeneralDiscussionReply reply) {
        DateTimeFormatter formatter = CommonUtil.getDateTimeFormatter();
        return new GeneralDiscussionReplyResponse(
                reply.getId(),
                reply.getContent(),
                formatter.format(reply.getCreatedDate()),
                formatter.format(reply.getModifiedDate()),
                reply.getAuthor().getUsername(),
                reply.getAuthor().getEmail()
        );
    }
}
