package com.fourgrid.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fourgrid.config.WechatConfig;
import com.fourgrid.dto.UserInfoDTO;
import com.fourgrid.dto.UserStatsDTO;
import com.fourgrid.dto.WechatLoginResponse;
import com.fourgrid.dto.WechatUserInfo;
import com.fourgrid.entity.User;
import com.fourgrid.mapper.UserMapper;
import com.fourgrid.service.TokenService;
import com.fourgrid.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.time.LocalDateTime;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private WechatConfig wechatConfig;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private ObjectMapper objectMapper;

    private static final String WECHAT_LOGIN_URL = "https://api.weixin.qq.com/sns/jscode2session";

    @Override
    public UserInfoDTO login(String code, WechatUserInfo wechatUserInfo) {
        try {
            // 构建请求URL
            String url = UriComponentsBuilder.fromHttpUrl(WECHAT_LOGIN_URL)
                    .queryParam("appid", wechatConfig.getAppid())
                    .queryParam("secret", wechatConfig.getSecret())
                    .queryParam("js_code", code)
                    .queryParam("grant_type", "authorization_code")
                    .build()
                    .toUriString();

            // 发送请求并获取响应
            String responseStr = restTemplate.getForObject(url, String.class);

            // 手动解析JSON
            WechatLoginResponse response = objectMapper.readValue(responseStr, WechatLoginResponse.class);
            if (response == null || response.getErrcode() != null) {
                throw new RuntimeException("微信登录失败：" + (response != null ? response.getErrmsg() : "未知错误"));
            }
            String openid = response.getOpenid();

            // 查找或创建用户
            User user = userMapper.findByOpenid(openid);
            if (user == null) {
                user = new User();
                user.setOpenid(openid);
                user.setNickname("微信用户");
                user.setAvatarUrl("https://mmbiz.qpic.cn/mmbiz/icTdbqWNOwNRna42FI242Lcia07jQodd2FJGIYQfG0LAJGFxM4FbnQP6yfMxBgJ0F3YRqJCJ1aPAK2dQagdusBZg/0");
                user.setCreatedAt(LocalDateTime.now());
                userMapper.insert(user);
            }

            // 生成自定义登录态
            String token = tokenService.generateToken(user);

            // 返回用户信息
            UserInfoDTO userInfoDTO = new UserInfoDTO();
            userInfoDTO.setUserId(user.getId());
            userInfoDTO.setNickName(user.getNickname());
            userInfoDTO.setAvatarUrl(user.getAvatarUrl());
            userInfoDTO.setToken(token);

            return userInfoDTO;
        } catch (Exception e) {
            throw new RuntimeException("微信登录处理失败：" + e.getMessage(), e);
        }
    }

    @Override
    public UserInfoDTO updateUserInfo(String token, UserInfoDTO userInfo) {
        User user = tokenService.getUserFromToken(token);

        // 只有在提供了新值的情况下才更新
        if (userInfo.getNickName() != null && !userInfo.getNickName().isEmpty()) {
            user.setNickname(userInfo.getNickName());
        }
        if (userInfo.getAvatarUrl() != null && !userInfo.getAvatarUrl().isEmpty()) {
            user.setAvatarUrl(userInfo.getAvatarUrl());
        }

        userMapper.update(user);

        // 返回最新的用户信息
        userInfo.setUserId(user.getId());
        userInfo.setNickName(user.getNickname());
        userInfo.setAvatarUrl(user.getAvatarUrl());
        return userInfo;
    }

    @Override
    public UserInfoDTO getCurrentUserInfo(String token) {
        User user = tokenService.getUserFromToken(token);

        UserInfoDTO userInfoDTO = new UserInfoDTO();
        userInfoDTO.setUserId(user.getId());
        userInfoDTO.setNickName(user.getNickname());
        userInfoDTO.setAvatarUrl(user.getAvatarUrl());
        userInfoDTO.setToken(token);

        return userInfoDTO;
    }

    @Override
    public UserStatsDTO getCurrentUserStats(String token) {
        User user = tokenService.getUserFromToken(token);

        UserStatsDTO stats = new UserStatsDTO();
        // TODO: 从数据库获取用户统计数据
        stats.setArtworkCount(0);
        stats.setViewCount(0);
        stats.setShareCount(0);

        return stats;
    }
}
