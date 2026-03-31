package com.couple.shop.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "services")
public class ServiceEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long publisherId;
    private String title;
    private String description;
    private BigDecimal price;
    private String status = "pending"; // "pending" | "approved" | "rejected"
    private Long reviewerId;
    private String reviewComment;
    private Boolean isOnShelf = false;
    private Boolean isWonderfulKitchen = false;
    private LocalDateTime createdAt = LocalDateTime.now();

    @PrePersist
    protected void onCreate() {
        if (createdAt == null) createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getPublisherId() { return publisherId; }
    public void setPublisherId(Long publisherId) { this.publisherId = publisherId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Long getReviewerId() { return reviewerId; }
    public void setReviewerId(Long reviewerId) { this.reviewerId = reviewerId; }
    public String getReviewComment() { return reviewComment; }
    public void setReviewComment(String reviewComment) { this.reviewComment = reviewComment; }
    public Boolean getIsOnShelf() { return isOnShelf; }
    public void setIsOnShelf(Boolean isOnShelf) { this.isOnShelf = isOnShelf; }
    public Boolean getIsWonderfulKitchen() { return isWonderfulKitchen; }
    public void setIsWonderfulKitchen(Boolean isWonderfulKitchen) { this.isWonderfulKitchen = isWonderfulKitchen; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
