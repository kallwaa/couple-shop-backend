package com.couple.shop.repository;

import com.couple.shop.entity.EntertainmentRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EntertainmentRecordRepository extends JpaRepository<EntertainmentRecord, Long> {
    List<EntertainmentRecord> findByUserIdOrderByCreatedAtDesc(Long userId);
    List<EntertainmentRecord> findAllByOrderByCreatedAtDesc();
    List<EntertainmentRecord> findByUserIdAndIsVisitedOrderByVisitedAtDesc(Long userId, Boolean isVisited);
    List<EntertainmentRecord> findByIsVisitedOrderByVisitedAtDesc(Boolean isVisited);
    List<EntertainmentRecord> findByIsVisitedOrderByCreatedAtDesc(Boolean isVisited);
    List<EntertainmentRecord> searchByKeyword(Long userId, String keyword);
    List<EntertainmentRecord> searchAllByKeyword(String keyword);
    Double findAverageRatingByUserId(Long userId);
    List<EntertainmentRecord> findByCategoryOrderByCreatedAtDesc(String category);
}
