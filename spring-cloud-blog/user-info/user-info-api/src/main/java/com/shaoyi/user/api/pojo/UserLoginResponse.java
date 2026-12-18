package com.shaoyi.user.api.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class UserLoginResponse {
    private Integer userId;
    private String token;
}
