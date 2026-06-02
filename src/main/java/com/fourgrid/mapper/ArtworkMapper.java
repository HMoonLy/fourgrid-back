package com.fourgrid.mapper;

import com.fourgrid.entity.Artwork;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ArtworkMapper {
    @Insert("INSERT INTO artwork (user_id, combined_url, layout_type, filter_id, created_at, view_count, share_count) " +
            "VALUES (#{userId}, #{combinedUrl}, #{layoutType}, #{filterId}, #{createdAt}, #{viewCount}, #{shareCount})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Artwork artwork);
    
    @Select("SELECT * FROM artwork WHERE id = #{id}")
    Artwork findById(Long id);
    
    @Select("SELECT * FROM artwork WHERE user_id = #{userId} ORDER BY created_at DESC")
    List<Artwork> findByUserId(Long userId);
    
    @Update("UPDATE artwork SET view_count = view_count + 1 WHERE id = #{id}")
    int incrementViewCount(Long id);
    
    @Update("UPDATE artwork SET share_count = share_count + 1 WHERE id = #{id}")
    int incrementShareCount(Long id);
} 