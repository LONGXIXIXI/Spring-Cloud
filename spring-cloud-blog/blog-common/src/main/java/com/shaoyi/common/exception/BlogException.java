package com.shaoyi.common.exception;

import com.shaoyi.common.enums.ResultCodeEnum;
import lombok.Data;

@Data
public class BlogException extends RuntimeException {
    private Integer code;
    private String errMsg;

    public BlogException(String errMsg) {
        this.code = ResultCodeEnum.FAIL.getCode();
        this.errMsg = errMsg;
    }

    public BlogException(String errMsg, Integer code) {
        this.errMsg = errMsg;
        this.code = code;
    }
}
