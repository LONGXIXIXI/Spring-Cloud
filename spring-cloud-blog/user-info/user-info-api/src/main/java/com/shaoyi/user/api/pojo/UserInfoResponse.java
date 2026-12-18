package com.shaoyi.user.api.pojo;


import lombok.Data;

@Data
public class UserInfoResponse {
    private Integer Id;
    private String userName;
    private String githubUrl;
}
