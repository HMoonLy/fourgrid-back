package com.fourgrid.service;

import com.fourgrid.entity.Filter;

import java.util.List;

public interface FilterService {
    Filter getFilter(Long filterId);
    List<Filter> getAllFilters();
    List<Filter> getFreeFilters();
} 