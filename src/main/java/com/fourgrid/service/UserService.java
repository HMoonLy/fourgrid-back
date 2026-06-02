package com.fourgrid.service;

import com.fourgrid.dto.UserInfoDTO;
import com.fourgrid.dto.UserStatsDTO;
import com.fourgrid.dto.WechatUserInfo;
import com.fourgrid.entity.User;

public interface UserService {
    UserInfoDTO login(String code, WechatUserInfo userInfo);
    UserInfoDTO updateUserInfo(String token, UserInfoDTO userInfo);
    UserInfoDTO getCurrentUserInfo(String token);
    UserStatsDTO getCurrentUserStats(String token);
} 