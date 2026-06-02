package com.fourgrid.service.impl;

import com.fourgrid.entity.Filter;
import com.fourgrid.mapper.FilterMapper;
import com.fourgrid.service.FilterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FilterServiceImpl implements FilterService {
    
    @Autowired
    private FilterMapper filterMapper;
    
    @Override
    public Filter getFilter(Long filterId) {
        return filterMapper.findById(filterId);
    }
    
    @Override
    public List<Filter> getAllFilters() {
        return filterMapper.findAll();
    }
    
    @Override
    public List<Filter> getFreeFilters() {
        return filterMapper.findAllFree();
    }
} 