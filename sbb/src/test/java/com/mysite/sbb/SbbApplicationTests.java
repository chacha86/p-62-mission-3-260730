package com.mysite.sbb;

import com.mysite.sbb.domain.board.qna.question.post.service.QuestionPostService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
class SbbApplicationTests {

    @Autowired
    private QuestionPostService questionService;

    @Test
    void testJpa() {}
}
