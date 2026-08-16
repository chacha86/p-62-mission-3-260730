package com.mysite.sbb.domain.board.qna.answer.post.constant;

import com.mysite.sbb.domain.board.qna.question.post.constant.QuestionPostConstraint;

public final class AnswerPostConstraint {
    public static final String API_VERSION_URL = "/api/v1";
    public static final String QUESTION_POST_ID_PATH_VARIABLE = "/{questionId}";
    public static final String ANSWER_POST_URL = "/answers";
    public static final String ANSWER_POST_ID_PATH_VARIABLE = "/{answerId}";
    public static final String ANSWER_POST_VOTE_URL = "/vote";

    public static final String ANSWER_POST_WITH_ID_PATH_VARIABLE =
            API_VERSION_URL + ANSWER_POST_URL + ANSWER_POST_ID_PATH_VARIABLE;

    public static final String ANSWER_POST_OF_QUESTION_POST_URL =
            QuestionPostConstraint.QUESTION_POST_ROOT_URL +
                    QUESTION_POST_ID_PATH_VARIABLE +
                    ANSWER_POST_URL;

    public static final String ANSWER_POST_VOTE_OF_ANSWER_POST_URL =
            ANSWER_POST_WITH_ID_PATH_VARIABLE + ANSWER_POST_VOTE_URL;

    public static final int CONTENT_MIN_LENGTH = 5;
    public static final int CONTENT_MAX_LENGTH = 2000;
    public static final String CONTENT_BLANK_ERROR =
            "내용은 공백일 수 없습니다.";
    public static final String CONTENT_LENGTH_ERROR =
            "내용은 " + CONTENT_MIN_LENGTH + "자 이상 " +
                    CONTENT_MAX_LENGTH + "자 이하여야 합니다.";
}
