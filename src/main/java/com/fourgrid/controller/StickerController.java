package com.fourgrid.controller;

import com.fourgrid.entity.Sticker;
import com.fourgrid.service.StickerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sticker")
public class StickerController {
    
    @Autowired
    private StickerService stickerService;
    
    @GetMapping("/{stickerId}")
    public Sticker getSticker(@PathVariable Long stickerId) {
        return stickerService.getSticker(stickerId);
    }
    
    @GetMapping
    public List<Sticker> getAllStickers() {
        return stickerService.getAllStickers();
    }
    
    @GetMapping("/category/{category}")
    public List<Sticker> getStickersByCategory(@PathVariable String category) {
        return stickerService.getStickersByCategory(category);
    }
    
    @GetMapping("/free")
    public List<Sticker> getFreeStickers() {
        return stickerService.getFreeStickers();
    }
    
    @GetMapping("/categories")
    public List<String> getAllCategories() {
        return stickerService.getAllCategories();
    }
} 