package com.mysite.sbb.domain.answer.reply.dto;

import com.mysite.sbb.domain.answer.content.entity.Answer;
import com.mysite.sbb.domain.user.entity.SiteUser;

public record AnswerReplyRequest(String content, SiteUser author, Answer answer) {
}
