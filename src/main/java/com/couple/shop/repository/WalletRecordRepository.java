package com.couple.shop.repository;

import com.couple.shop.entity.WalletRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface WalletRecordRepository extends JpaRepository<WalletRecord, Long> {
    List<WalletRecord> findByUserIdOrderByCreatedAtDesc(Long userId);
    List<WalletRecord> findAllByOrderByCreatedAtDesc();
}
