package com.mysite.sbb.domain.board.category.constant;

public final class PostCategoryConstraint {
    public static final String API_URL = "/api/v1";
    public static final String POST_CATEGORY_URL = "/post-categories";
    public static final String ID_PATH_VARIABLE = "/{id}";

    public static final String POST_CATEGORY_API_URL =
            API_URL + POST_CATEGORY_URL;

    public static final int MIN_NAME_LENGTH = 2;
    public static final int MAX_NAME_LENGTH = 50;
    public static final String NAME_BLANK_MESSAGE =
            "카테고리 이름은 필수 입력 항목입니다.";
    public static final String NAME_LENGTH_MESSAGE =
            "카테고리 이름은 " + MIN_NAME_LENGTH + "자 이상 " +
                    MAX_NAME_LENGTH + "자 이하여야 합니다.";

}
