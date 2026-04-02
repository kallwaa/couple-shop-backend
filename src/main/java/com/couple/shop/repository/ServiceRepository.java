package com.couple.shop.repository;

import com.couple.shop.entity.ServiceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface ServiceRepository extends JpaRepository<ServiceEntity, Long> {
    List<ServiceEntity> findByPublisherId(Long publisherId);
    List<ServiceEntity> findByReviewerIdAndStatus(Long reviewerId, String status);
    List<ServiceEntity> findByStatus(String status);
    List<ServiceEntity> findByStatusAndPublisherId(String status, Long publisherId);
    List<ServiceEntity> findAllByOrderByCreatedAtDesc();
    List<ServiceEntity> findByIsOnShelfTrue();
    List<ServiceEntity> findByIsWonderfulKitchenTrueAndIsOnShelfTrue();

    @Query("SELECT COUNT(s) FROM ServiceEntity s WHERE s.publisherId IN " +
           "(SELECT u.id FROM com.couple.shop.entity.User u WHERE u.gender = '男')")
    Long countByBoyfriend();

    @Query("SELECT COUNT(s) FROM ServiceEntity s WHERE s.publisherId IN " +
           "(SELECT u.id FROM com.couple.shop.entity.User u WHERE u.gender = '女')")
    Long countByGirlfriend();

    @Query("SELECT COUNT(s) FROM ServiceEntity s")
    Long countTotal();
}
