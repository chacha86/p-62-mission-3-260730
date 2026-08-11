package com.mysite.sbb.domain.general.content.dto;

import com.mysite.sbb.domain.general.content.entity.GeneralDiscussion;
import com.mysite.sbb.global.config.CommonUtil;

import java.time.format.DateTimeFormatter;

public record GeneralDiscussionResponse(
        Long id,
        String subject,
        String content,
        String createdDate,
        String modifiedDate,
        String authorUsername,
        String authorEmail
) {
    public static GeneralDiscussionResponse from(GeneralDiscussion discussion) {
        DateTimeFormatter formatter = CommonUtil.getDateTimeFormatter();
        return new GeneralDiscussionResponse(
                discussion.getId(),
                discussion.getSubject(),
                discussion.getContent(),
                formatter.format(discussion.getCreatedDate()),
                formatter.format(discussion.getModifiedDate()),
                discussion.getAuthor().getUsername(),
                discussion.getAuthor().getEmail()
        );
    }
}
