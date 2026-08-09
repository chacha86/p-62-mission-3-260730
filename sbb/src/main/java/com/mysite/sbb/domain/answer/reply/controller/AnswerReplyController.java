package com.mysite.sbb.domain.answer.reply.controller;

import com.mysite.sbb.domain.answer.reply.service.AnswerReplyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping("/answer/reply")
public class AnswerReplyController {
    private final AnswerReplyService answerReplyService;


}
