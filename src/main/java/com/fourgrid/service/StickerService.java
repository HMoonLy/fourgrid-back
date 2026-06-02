package com.fourgrid.service;

import com.fourgrid.entity.Sticker;

import java.util.List;

public interface StickerService {
    Sticker getSticker(Long stickerId);
    List<Sticker> getAllStickers();
    List<Sticker> getStickersByCategory(String category);
    List<Sticker> getFreeStickers();
    List<String> getAllCategories();
} 