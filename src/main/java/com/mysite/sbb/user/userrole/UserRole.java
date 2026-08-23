package com.mysite.sbb.user.userrole;

import lombok.Getter;

//값을 변경 할 필요가 없으니 @Setter는 사용 X
@Getter
public enum UserRole {

    admin("role_admin"),
    user("role_user");

    UserRole(String value){
        this.value = value;
    }

    private String value;

}
