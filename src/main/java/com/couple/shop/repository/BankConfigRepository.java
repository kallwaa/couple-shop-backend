package com.couple.shop.repository;

import com.couple.shop.entity.BankConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface BankConfigRepository extends JpaRepository<BankConfig, Long> {
    Optional<BankConfig> findByConfigKey(String configKey);
}
