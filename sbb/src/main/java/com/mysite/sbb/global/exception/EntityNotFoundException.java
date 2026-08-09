package com.mysite.sbb.global.exception;

import com.mysite.sbb.global.dto.ErrorCode;

public class EntityNotFoundException extends BusinessException {
    public EntityNotFoundException() {
        super(ErrorCode.RESOURCE_NOT_FOUND);
    }
}
