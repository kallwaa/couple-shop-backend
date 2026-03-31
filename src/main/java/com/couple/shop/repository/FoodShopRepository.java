package com.couple.shop.repository;

import com.couple.shop.entity.FoodShop;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FoodShopRepository extends JpaRepository<FoodShop, Long> {
    List<FoodShop> findByUserIdOrderByCreatedAtDesc(Long userId);
    List<FoodShop> findByUserIdAndIsVisitedOrderByVisitedAtDesc(Long userId, Boolean isVisited);
    List<FoodShop> findByIsVisitedOrderByVisitedAtDesc(Boolean isVisited);
    List<FoodShop> findByIsVisitedOrderByCreatedAtDesc(Boolean isVisited);
    List<FoodShop> searchByKeyword(Long userId, String keyword);
    Double findAverageRatingByUserId(Long userId);
    List<FoodShop> findAllByOrderByCreatedAtDesc();
}
