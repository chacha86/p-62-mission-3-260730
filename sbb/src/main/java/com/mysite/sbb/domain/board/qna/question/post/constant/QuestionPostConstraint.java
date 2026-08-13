package com.mysite.sbb.domain.board.qna.question.post.constant;

public final class QuestionPostConstraint {
    public static final String QUESTION_POST_ROOT_URL = "/api/v1/qna/questions";
    public static final String ID_PATH_VARIABLE_URL = "/{id}";

    public static final int TITLE_MIN_LENGTH = 5;
    public static final int TITLE_MAX_LENGTH = 200;
    public static final String TITLE_BLANK_ERROR =
            "제목은 공백일 수 없습니다.";
    public static final String TITLE_LENGTH_ERROR =
            "제목은 " + TITLE_MIN_LENGTH + "자 이상 " +
                    TITLE_MAX_LENGTH + "자 이하여야 합니다.";

    public static final int CONTENT_MIN_LENGTH = 5;
    public static final int CONTENT_MAX_LENGTH = 2000;
    public static final String CONTENT_BLANK_ERROR =
            "내용은 공백일 수 없습니다.";
    public static final String CONTENT_LENGTH_ERROR =
            "내용은 " + CONTENT_MIN_LENGTH + "자 이상 " +
                    CONTENT_MAX_LENGTH + "자 이하여야 합니다.";
}
