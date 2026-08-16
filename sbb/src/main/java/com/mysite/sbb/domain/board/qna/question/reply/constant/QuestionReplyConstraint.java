package com.mysite.sbb.domain.board.qna.question.reply.constant;

import com.mysite.sbb.domain.board.qna.question.post.constant.QuestionPostConstraint;

public final class QuestionReplyConstraint {
    public static final String API_VERSION_URL = "/api/v1";
    public static final String QUESTION_POST_URL =
            QuestionPostConstraint.QUESTION_POST_URL;
    public static final String QUESTION_POST_ID_PATH_VARIABLE = "/{questionId}";
    public static final String QUESTION_REPLY_URL = "/reply";
    public static final String QUESTION_REPLY_PATH_VARIABLE = "/{replyId}";
    public static final String SHALLOW_DELETE_URL = "/shallow-delete";
    public static final String DEEP_DELETE_URL = "/deep-delete";

    public static final String QUESTION_REPLY_WITH_POST_URL =
            API_VERSION_URL + QUESTION_POST_URL + QUESTION_POST_ID_PATH_VARIABLE + QUESTION_REPLY_URL;

    public static final String QUESTION_REPLY_WITH_SHALLOW_DELETE_URL =
            QUESTION_REPLY_PATH_VARIABLE + SHALLOW_DELETE_URL;
    public static final String QUESTION_REPLY_WITH_DEEP_DELETE_URL =
            QUESTION_REPLY_PATH_VARIABLE + DEEP_DELETE_URL;

    public static final int QUESTION_REPLY_MIN_LENGTH = 2;
    public static final int QUESTION_REPLY_MAX_LENGTH = 2000;
    public static final String QUESTION_REPLY_BLANK_ERROR =
            "댓글은 공백일 수 없습니다.";
    public static final String QUESTION_REPLY_LENGTH_ERROR =
            "댓글의 길이는 " + QUESTION_REPLY_MIN_LENGTH + "자 이상 " +
                    QUESTION_REPLY_MAX_LENGTH + "자 이하여야 합니다.";
}
