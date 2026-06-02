package com.fourgrid.mapper;

import com.fourgrid.entity.Sticker;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface StickerMapper {
    @Select("SELECT * FROM sticker WHERE id = #{id}")
    Sticker findById(Long id);
    
    @Select("SELECT * FROM sticker ORDER BY category, id")
    List<Sticker> findAll();
    
    @Select("SELECT * FROM sticker WHERE category = #{category} ORDER BY id")
    List<Sticker> findByCategory(String category);
    
    @Select("SELECT * FROM sticker WHERE is_free = true ORDER BY category, id")
    List<Sticker> findAllFree();
    
    @Select("SELECT DISTINCT category FROM sticker ORDER BY category")
    List<String> findAllCategories();
} 