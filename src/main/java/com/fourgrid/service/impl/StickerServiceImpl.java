package com.fourgrid.service.impl;

import com.fourgrid.entity.Sticker;
import com.fourgrid.mapper.StickerMapper;
import com.fourgrid.service.StickerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StickerServiceImpl implements StickerService {
    
    @Autowired
    private StickerMapper stickerMapper;
    
    @Override
    public Sticker getSticker(Long stickerId) {
        return stickerMapper.findById(stickerId);
    }
    
    @Override
    public List<Sticker> getAllStickers() {
        return stickerMapper.findAll();
    }
    
    @Override
    public List<Sticker> getStickersByCategory(String category) {
        return stickerMapper.findByCategory(category);
    }
    
    @Override
    public List<Sticker> getFreeStickers() {
        return stickerMapper.findAllFree();
    }
    
    @Override
    public List<String> getAllCategories() {
        return stickerMapper.findAllCategories();
    }
} 