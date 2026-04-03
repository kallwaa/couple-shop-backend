package com.couple.shop.dto;

public class ServiceCountDTO {
    private Long all;
    private Long onShelf;
    private Long pending;
    private Long wonderfulKitchen;

    public ServiceCountDTO() {}

    public ServiceCountDTO(Long all, Long onShelf, Long pending, Long wonderfulKitchen) {
        this.all = all;
        this.onShelf = onShelf;
        this.pending = pending;
        this.wonderfulKitchen = wonderfulKitchen;
    }

    public Long getAll() { return all; }
    public void setAll(Long all) { this.all = all; }
    public Long getOnShelf() { return onShelf; }
    public void setOnShelf(Long onShelf) { this.onShelf = onShelf; }
    public Long getPending() { return pending; }
    public void setPending(Long pending) { this.pending = pending; }
    public Long getWonderfulKitchen() { return wonderfulKitchen; }
    public void setWonderfulKitchen(Long wonderfulKitchen) { this.wonderfulKitchen = wonderfulKitchen; }
}
