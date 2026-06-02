package com.fourgrid.service;

import com.fourgrid.entity.User;

public interface TokenService {
    String generateToken(User user);
    User getUserFromToken(String token);
    void invalidateToken(String token);
} 