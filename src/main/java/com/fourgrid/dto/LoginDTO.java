package com.fourgrid.dto;

import jakarta.validation.constraints.NotNull;

public class LoginDTO {
    @NotNull(message = "登录code不能为空")
    private String code;
    
    private WechatUserInfo userInfo;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public WechatUserInfo getUserInfo() {
        return userInfo;
    }

    public void setUserInfo(WechatUserInfo userInfo) {
        this.userInfo = userInfo;
    }
} 