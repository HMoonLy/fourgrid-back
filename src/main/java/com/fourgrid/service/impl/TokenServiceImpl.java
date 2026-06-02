package com.fourgrid.service.impl;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.fourgrid.entity.User;
import com.fourgrid.mapper.UserMapper;
import com.fourgrid.service.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class TokenServiceImpl implements TokenService {
    
    @Value("${jwt.secret}")
    private String secret;
    
    @Autowired
    private UserMapper userMapper;
    
    @Override
    public String generateToken(User user) {
        return JWT.create()
                .withClaim("userId", user.getId())
                .withClaim("openid", user.getOpenid())
                .sign(Algorithm.HMAC256(secret));
    }
    
    @Override
    public User getUserFromToken(String token) {
        if (token == null) {
            throw new RuntimeException("Invalid token");
        }
        
        DecodedJWT jwt = JWT.require(Algorithm.HMAC256(secret))
                .build()
                .verify(token);
        
        Long userId = jwt.getClaim("userId").asLong();
        return userMapper.findById(userId);
    }
    
    @Override
    public void invalidateToken(String token) {
        // 可以实现 token 黑名单等机制
    }
} 