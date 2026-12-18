package com.shaoyi.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
public enum ResultCodeEnum {
    SUCCESS(200),
    FAIL(-1),
    UNLOGIN(-2),
    ;
    @Getter
    private int code;
}
