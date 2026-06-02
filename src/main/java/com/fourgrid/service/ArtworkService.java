package com.fourgrid.service;

import com.fourgrid.dto.CreateArtworkDTO;
import com.fourgrid.entity.Artwork;

import java.util.List;

public interface ArtworkService {
    Artwork createArtwork(CreateArtworkDTO dto);
    Artwork getArtwork(Long artworkId);
    List<Artwork> getCurrentUserArtworks(String token);
    void incrementViewCount(Long artworkId);
    void incrementShareCount(Long artworkId);
} 