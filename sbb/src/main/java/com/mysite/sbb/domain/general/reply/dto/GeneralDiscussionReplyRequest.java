package com.mysite.sbb.domain.general.reply.dto;

import com.mysite.sbb.domain.user.entity.SiteUser;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record GeneralDiscussionReplyRequest(
        @Size(min = 2, max = 2000, message = "내용은 2자 이상 2000자 이하여야 합니다.")
        String content,

        @NotNull(message = "작성자는 필수입니다.")
        SiteUser author
) {
}
