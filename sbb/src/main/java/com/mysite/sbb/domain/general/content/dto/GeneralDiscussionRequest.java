package com.mysite.sbb.domain.general.content.dto;

import com.mysite.sbb.domain.user.entity.SiteUser;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record GeneralDiscussionRequest(
        @Size(min = 2, max = 100,
                message = "제목은 2자 이상 100자 이하로 입력해주세요.")
        String subject,

        @Size(min = 2, max = 10000,
                message = "내용은 2자 이상 10000자 이하로 입력해주세요.")
        String content,

        @NotNull(message = "작성자는 필수 입력 항목입니다.")
        SiteUser author
) {
}
