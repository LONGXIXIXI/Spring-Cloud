package com.shaoyi.user.api.pojo;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

@Data
public class UserLoginRequest {

    @NotBlank(message = "用户名不能为空")
    @Length(max = 20 , message = "用户名不能超过20个字符")
    private String userName;

    @NotBlank(message = "密码不能为空")
    @Length(max = 20 , message = "密码不能超过20个字符")
    private String password;
}
