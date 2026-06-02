package com.fourgrid.controller;

import com.fourgrid.dto.CreateArtworkDTO;
import com.fourgrid.entity.Artwork;
import com.fourgrid.service.ArtworkService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/artwork")
public class ArtworkController {
    
    @Autowired
    private ArtworkService artworkService;
    
    @PostMapping
    public Artwork createArtwork(
            @RequestHeader("Authorization") String token,
            @Valid @RequestBody CreateArtworkDTO dto) {
        return artworkService.createArtwork(dto);
    }
    
    @GetMapping("/{artworkId}")
    public Artwork getArtwork(@PathVariable Long artworkId) {
        return artworkService.getArtwork(artworkId);
    }
    
    @GetMapping("/user")
    public List<Artwork> getUserArtworks(@RequestHeader("Authorization") String token) {
        return artworkService.getCurrentUserArtworks(token);
    }
    
    @PutMapping("/{artworkId}/view")
    public void incrementViewCount(@PathVariable Long artworkId) {
        artworkService.incrementViewCount(artworkId);
    }
    
    @PutMapping("/{artworkId}/share")
    public void incrementShareCount(@PathVariable Long artworkId) {
        artworkService.incrementShareCount(artworkId);
    }
} 