package com.shaoyi.common.pojo;

import com.shaoyi.common.enums.ResultCodeEnum;
import lombok.Data;

@Data
public class Result<T> {
    private int code;
    private String message;
    private T data;

    public static <T> Result<T> success(T data){
        Result result = new Result();
        result.setCode(ResultCodeEnum.SUCCESS.getCode());
        result.setData(data);
        return result;
    }

    public static <T> Result<T> fail(String errMsg){
        Result result = new Result();
        result.setCode(ResultCodeEnum.FAIL.getCode());
        result.setMessage(errMsg);
        return result;
    }

    public static <T> Result<T> unlogin(){
        Result result = new Result();
        result.setCode(ResultCodeEnum.UNLOGIN.getCode());
        result.setMessage("用户未登录");
        return result;
    }

}
