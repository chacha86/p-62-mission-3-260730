package com.mysite.sbb.domain.board.qna.answer.post.constant;

public final class AnswerPostConstraint {
    public static final int CONTENT_MIN_LENGTH = 5;
    public static final int CONTENT_MAX_LENGTH = 2000;
    public static final String CONTENT_BLANK_MESSAGE =
            "내용은 공백일 수 없습니다.";
    public static final String CONTENT_LENGTH_MESSAGE =
            "내용은 " + CONTENT_MIN_LENGTH + "자 이상 " +
                    CONTENT_MAX_LENGTH + "자 이하여야 합니다.";
}
