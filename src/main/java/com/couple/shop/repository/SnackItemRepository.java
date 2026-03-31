package com.couple.shop.repository;

import com.couple.shop.entity.SnackItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SnackItemRepository extends JpaRepository<SnackItem, Long> {
    List<SnackItem> findByEnabledTrueOrderByCreatedAtDesc();
    List<SnackItem> findAllByOrderByCreatedAtDesc();
    List<SnackItem> findByOwnerIdOrderByCreatedAtDesc(Long ownerId);
}
