package com.mysite.sbb.domain.question.reply.dto;

import com.mysite.sbb.domain.question.content.entity.Question;
import com.mysite.sbb.domain.user.entity.SiteUser;

public record QuestionReplyRequest(String content, SiteUser author, Question question) {
}
