package com.fourgrid.mapper;

import com.fourgrid.entity.Filter;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface FilterMapper {
    @Select("SELECT * FROM filter WHERE id = #{id}")
    Filter findById(Long id);
    
    @Select("SELECT * FROM filter ORDER BY id")
    List<Filter> findAll();
    
    @Select("SELECT * FROM filter WHERE is_free = true ORDER BY id")
    List<Filter> findAllFree();
} 