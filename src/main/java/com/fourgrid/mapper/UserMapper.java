package com.fourgrid.mapper;

import com.fourgrid.entity.User;
import org.apache.ibatis.annotations.*;

@Mapper
public interface UserMapper {
    @Select("SELECT * FROM user WHERE openid = #{openid}")
    User findByOpenid(String openid);
    
    @Insert("INSERT INTO user (openid, nickname, avatar_url, created_at) VALUES (#{openid}, #{nickname}, #{avatarUrl}, #{createdAt})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(User user);
    
    @Update("UPDATE user SET nickname = #{nickname}, avatar_url = #{avatarUrl} WHERE id = #{id}")
    int update(User user);
    
    @Select("SELECT * FROM user WHERE id = #{id}")
    User findById(Long id);
} 