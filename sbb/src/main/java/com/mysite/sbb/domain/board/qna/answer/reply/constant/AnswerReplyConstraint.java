package com.mysite.sbb.domain.board.qna.answer.reply.constant;

public final class AnswerReplyConstraint {
    public static final String API_VERSION_URL = "/api/v1";
    public static final String ANSWER_POST_URL = "/answer";
    public static final String ANSWER_POST_ID_PATH_VARIABLE = "/{postId}";
    public static final String ANSWER_REPLY_POST_URL = "/reply";
    public static final String ANSWER_REPLY_POST_ID_PATH_VARIABLE = "/{replyId}";
    public static final String SHALLOW_DELETE_URL = "/shallow-delete";
    public static final String DEEP_DELETE_URL = "/deep-delete";

    public static final String ANSWER_REPLY_ROOT_URL =
            API_VERSION_URL +
            ANSWER_POST_URL +
            ANSWER_POST_ID_PATH_VARIABLE +
            ANSWER_REPLY_POST_URL;

    public static final String ANSWER_REPLY_WITH_SHALLOW_DELETE_URL =
            ANSWER_REPLY_POST_ID_PATH_VARIABLE + SHALLOW_DELETE_URL;
    public static final String ANSWER_REPLY_WITH_DEEP_DELETE_URL =
            ANSWER_REPLY_POST_ID_PATH_VARIABLE + DEEP_DELETE_URL;

    public static final int CONTENT_MIN_LENGTH = 2;
    public static final int CONTENT_MAX_LENGTH = 2000;
    public static final String CONTENT_BLANK_ERROR = "댓글은 공백일 수 없습니다.";
    public static final String CONTENT_LENGTH_ERROR =
            "댓글은 " + CONTENT_MIN_LENGTH + "자 이상 " +
                    CONTENT_MAX_LENGTH + "자 이하여야 합니다.";
}
