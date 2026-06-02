package com.fourgrid.entity;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class Artwork {
    private Long id;
    private Long userId;
    private String combinedUrl;
    private String layoutType;
    private Integer filterId;
    private String borderColor;
    private Integer patternType;
    private LocalDateTime createdAt;
    private Integer viewCount;
    private Integer shareCount;
}
