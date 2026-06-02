package com.fourgrid.service.impl;

import com.fourgrid.dto.CreateArtworkDTO;
import com.fourgrid.entity.Artwork;
import com.fourgrid.entity.User;
import com.fourgrid.mapper.ArtworkMapper;
import com.fourgrid.service.ArtworkService;
import com.fourgrid.service.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ArtworkServiceImpl implements ArtworkService {

    @Autowired
    private ArtworkMapper artworkMapper;

    @Autowired
    private TokenService tokenService;

    @Override
    public Artwork createArtwork(CreateArtworkDTO dto) {
        User user = tokenService.getUserFromToken(dto.getToken());

        Artwork artwork = new Artwork();
        artwork.setUserId(user.getId());
        artwork.setCombinedUrl(dto.getCombinedUrl());
        artwork.setLayoutType(dto.getLayoutType());
        artwork.setFilterId(Math.toIntExact(dto.getFilterId()));
        artwork.setCreatedAt(LocalDateTime.now());
        artwork.setViewCount(0);
        artwork.setShareCount(0);

        artworkMapper.insert(artwork);
        return artwork;
    }

    @Override
    public Artwork getArtwork(Long artworkId) {
        return artworkMapper.findById(artworkId);
    }

    @Override
    public List<Artwork> getCurrentUserArtworks(String token) {
        User user = tokenService.getUserFromToken(token);
        return artworkMapper.findByUserId(user.getId());
    }

    @Override
    public void incrementViewCount(Long artworkId) {
        artworkMapper.incrementViewCount(artworkId);
    }

    @Override
    public void incrementShareCount(Long artworkId) {
        artworkMapper.incrementShareCount(artworkId);
    }
}
