package com.fourgrid.controller;

import com.fourgrid.dto.LoginDTO;
import com.fourgrid.dto.UserInfoDTO;
import com.fourgrid.dto.UserStatsDTO;
import com.fourgrid.entity.User;
import com.fourgrid.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDTO loginDTO) {
        UserInfoDTO userInfo = userService.login(loginDTO.getCode(), loginDTO.getUserInfo());
        
        Map<String, Object> response = new HashMap<>();
        response.put("sessionId", userInfo.getToken()); // 使用token作为sessionId
        response.put("userInfo", userInfo);
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/info")
    public UserInfoDTO getUserInfo(@RequestHeader("X-Session-Id") String sessionId) {
        return userService.getCurrentUserInfo(sessionId);
    }
    
    @GetMapping("/stats")
    public UserStatsDTO getUserStats(@RequestHeader("X-Session-Id") String sessionId) {
        return userService.getCurrentUserStats(sessionId);
    }
    
    @PutMapping("/info")
    public UserInfoDTO updateUserInfo(
            @RequestHeader("X-Session-Id") String sessionId,
            @RequestBody UserInfoDTO userInfo) {
        return userService.updateUserInfo(sessionId, userInfo);
    }
} 