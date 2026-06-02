package com.fourgrid.dto;

import jakarta.validation.constraints.NotNull;

public class CreateArtworkDTO {
    @NotNull(message = "用户ID不能为空")
    private Long userId;

    @NotNull(message = "作品URL不能为空")
    private String combinedUrl;

    @NotNull(message = "布局类型不能为空")
    private String layoutType;

    private Long filterId;

    private String token;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getCombinedUrl() {
        return combinedUrl;
    }

    public void setCombinedUrl(String combinedUrl) {
        this.combinedUrl = combinedUrl;
    }

    public String getLayoutType() {
        return layoutType;
    }

    public void setLayoutType(String layoutType) {
        this.layoutType = layoutType;
    }

    public Long getFilterId() {
        return filterId;
    }

    public void setFilterId(Long filterId) {
        this.filterId = filterId;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
} 