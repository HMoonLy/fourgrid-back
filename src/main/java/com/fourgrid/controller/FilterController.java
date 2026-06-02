package com.fourgrid.controller;

import com.fourgrid.entity.Filter;
import com.fourgrid.service.FilterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/filter")
public class FilterController {
    
    @Autowired
    private FilterService filterService;
    
    @GetMapping("/{filterId}")
    public Filter getFilter(@PathVariable Long filterId) {
        return filterService.getFilter(filterId);
    }
    
    @GetMapping
    public List<Filter> getAllFilters() {
        return filterService.getAllFilters();
    }
    
    @GetMapping("/free")
    public List<Filter> getFreeFilters() {
        return filterService.getFreeFilters();
    }
} 