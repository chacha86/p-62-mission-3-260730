package com.mysite.sbb.domain.qna.question.reply.dto;

import com.mysite.sbb.domain.qna.question.content.entity.Question;
import com.mysite.sbb.domain.user.entity.SiteUser;

public record QuestionReplyRequest(String content, SiteUser author, Question question) {
}
