package com.couple.shop.service;

import com.couple.shop.entity.BankConfig;
import com.couple.shop.entity.User;
import com.couple.shop.repository.BankConfigRepository;
import com.couple.shop.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class BankService {

    @Autowired
    private BankConfigRepository bankConfigRepository;

    @Autowired
    private UserRepository userRepository;

    public List<BankConfig> getAllConfigs() {
        return bankConfigRepository.findAll();
    }

    public Optional<BankConfig> getConfigByKey(String key) {
        return bankConfigRepository.findByConfigKey(key);
    }

    public BankConfig createConfig(BankConfig config) {
        return bankConfigRepository.save(config);
    }

    public BankConfig updateConfig(Long id, BankConfig config) {
        BankConfig existing = bankConfigRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("配置不存在"));
        existing.setConfigKey(config.getConfigKey());
        existing.setConfigValue(config.getConfigValue());
        existing.setDescription(config.getDescription());
        return bankConfigRepository.save(existing);
    }

    @Transactional
    public void processReward(Long fromUserId, Long toUserId, BigDecimal amount, String reason) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("奖励金额必须大于0");
        }
        // 扣除奖励人余额
        Optional<BankConfig> rewardConfig = bankConfigRepository.findByConfigKey("reward_amount");
        if (rewardConfig.isPresent()) {
            BigDecimal maxReward = new BigDecimal(rewardConfig.get().getConfigValue());
            if (amount.compareTo(maxReward) > 0) {
                throw new RuntimeException("单次奖励金额不能超过" + maxReward);
            }
        }
        Optional<User> fromUser = userRepository.findById(fromUserId);
        if (fromUser.isPresent() && fromUser.get().getWalletBalance().compareTo(amount) < 0) {
            throw new RuntimeException("余额不足");
        }
        if (fromUser.isPresent()) {
            User u = fromUser.get();
            u.setWalletBalance(u.getWalletBalance().subtract(amount));
            userRepository.save(u);
        }
        // 增加收款人余额
        Optional<User> toUser = userRepository.findById(toUserId);
        if (toUser.isPresent()) {
            User u = toUser.get();
            u.setWalletBalance(u.getWalletBalance().add(amount));
            userRepository.save(u);
        }
    }

    @Transactional
    public void processFine(Long userId, BigDecimal amount, String reason) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("罚款金额必须大于0");
        }
        Optional<BankConfig> fineConfig = bankConfigRepository.findByConfigKey("fine_amount");
        if (fineConfig.isPresent()) {
            BigDecimal maxFine = new BigDecimal(fineConfig.get().getConfigValue());
            if (amount.compareTo(maxFine) > 0) {
                throw new RuntimeException("单次罚款金额不能超过" + maxFine);
            }
        }
        Optional<User> user = userRepository.findById(userId);
        if (user.isPresent()) {
            User u = user.get();
            if (u.getWalletBalance().compareTo(amount) < 0) {
                u.setWalletBalance(BigDecimal.ZERO);
            } else {
                u.setWalletBalance(u.getWalletBalance().subtract(amount));
            }
            userRepository.save(u);
        }
    }
}
