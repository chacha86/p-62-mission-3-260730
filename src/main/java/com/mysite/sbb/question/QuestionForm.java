package com.mysite.sbb.question;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QuestionForm {

    @NotBlank(message = "제목은 필수항목 입니다")
    @Size(min = 10, max=100)
    private String subject;

    @NotBlank(message="내용은 필수항목 입니다")
    @Size(min = 1, max=200)
    private String content;
}
