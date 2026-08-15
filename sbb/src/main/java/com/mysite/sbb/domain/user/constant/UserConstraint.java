package com.mysite.sbb.domain.user.constant;

public final class UserConstraint {
    public static final String API_VERSION_URL = "/api/v1";
    public static final String USER_URL = "/user";
    public static final String OAUTH2_URL = "/oauth2";
    public static final String SIGN_UP_URL = "/signup";
    public static final String SIGN_IN_URL = "/signin";
    public static final String SIGN_OUT_URL = "/signout";
    public static final String PASSWORD_URL = "/password";
    public static final String CHANGE_URL = "/change";
    public static final String RESET_URL = "/reset";

    public static final String USER_ROOT_URL =
            API_VERSION_URL + USER_URL;

    public static final String FULL_LOCAL_SIGN_UP_URL =
            USER_ROOT_URL + SIGN_UP_URL;
    public static final String FULL_LOCAL_SIGN_IN_URL =
            USER_ROOT_URL + SIGN_IN_URL;
    public static final String FULL_LOCAL_SIGN_OUT_URL =
            USER_ROOT_URL + SIGN_OUT_URL;

    public static final String FULL_OAUTH2_URL =
            USER_ROOT_URL + OAUTH2_URL;

    public static final String PASSWORD_CHANGE_URL =
            PASSWORD_URL + CHANGE_URL;
    public static final String PASSWORD_RESET_URL =
            PASSWORD_URL + RESET_URL;

    public static final int USERNAME_MIN_LENGTH = 2;
    public static final int USERNAME_MAX_LENGTH = 16;
    public static final String USERNAME_BLANK_ERROR =
            "사용자 이름은 공백일 수 없습니다.";
    public static final String USERNAME_LENGTH_ERROR =
            "사용자 이름은 " + USERNAME_MIN_LENGTH + "~" +
                    USERNAME_MAX_LENGTH + "자 사이여야 합니다.";

    public static final int PASSWORD_MIN_LENGTH = 8;
    public static final int PASSWORD_MAX_LENGTH = 32;
    public static final String PASSWORD_BLANK_ERROR =
            "비밀번호는 공백일 수 없습니다.";
    public static final String PASSWORD_LENGTH_ERROR =
            "비밀번호는 " + PASSWORD_MIN_LENGTH + "~" +
                    PASSWORD_MAX_LENGTH + "자 사이여야 합니다.";

    public static final String PASSWORD_MATCH_ERROR =
            "비밀번호가 일치하지 않습니다.";

    public static final String EMAIL_BLANK_ERROR =
            "이메일은 공백일 수 없습니다.";
    public static final String EMAIL_FORMAT_ERROR =
            "이메일 방식이 올바르지 않습니다.";
    public static final String EMAIL_DUPLICATE_ERROR =
            "이미 사용중인 이메일입니다.";
    public static final String EMAIL_NOT_FOUND_ERROR =
            "존재하지 않는 이메일입니다.";

    public static final String USER_SIGNIN_COMPLETE =
            "로그인에 성공했습니다.";
    public static final String USER_SIGNOUT_COMPLETE =
            "로그아웃에 성공했습니다.";
}
