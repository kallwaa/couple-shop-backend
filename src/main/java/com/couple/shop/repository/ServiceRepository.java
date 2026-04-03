package com.couple.shop.repository;

import com.couple.shop.entity.ServiceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ServiceRepository extends JpaRepository<ServiceEntity, Long> {
    List<ServiceEntity> findByPublisherId(Long publisherId);
    List<ServiceEntity> findByReviewerIdAndStatus(Long reviewerId, String status);
    List<ServiceEntity> findByStatus(String status);
    List<ServiceEntity> findByStatusAndPublisherId(String status, Long publisherId);
    List<ServiceEntity> findAllByOrderByCreatedAtDesc();
    List<ServiceEntity> findByIsOnShelfTrue();
    List<ServiceEntity> findByIsWonderfulKitchenTrueAndIsOnShelfTrue();

    long countByIsOnShelf(boolean isOnShelf);
    long countByStatus(String status);
    long countByIsWonderfulKitchen(boolean isWonderfulKitchen);
}
