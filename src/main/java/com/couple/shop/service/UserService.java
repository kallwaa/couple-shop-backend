package com.couple.shop.service;

import com.couple.shop.entity.User;
import com.couple.shop.entity.WalletRecord;
import com.couple.shop.repository.UserRepository;
import com.couple.shop.repository.WalletRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private WalletRecordRepository walletRecordRepository;

    public Optional<User> login(String username, String password) {
        return userRepository.findByUsernameAndPassword(username, password);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    @Transactional
    public User addWalletBalance(Long userId, BigDecimal amount, String type, Long relatedUserId) {
        return addWalletBalance(userId, amount, type, relatedUserId, null, null);
    }

    @Transactional
    public User addWalletBalance(Long userId, BigDecimal amount, String type, Long relatedUserId, String reason, Long operatorId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
        user.setWalletBalance(user.getWalletBalance().add(amount));
        userRepository.save(user);

        WalletRecord record = new WalletRecord();
        record.setUserId(userId);
        record.setType(type);
        record.setAmount(amount);
        record.setReason(reason != null ? reason : type);
        record.setRelatedUserId(relatedUserId);
        walletRecordRepository.save(record);
        return user;
    }

    @Transactional
    public void deductWalletBalance(Long userId, BigDecimal amount, String reason, String type, Long relatedUserId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
        if (user.getWalletBalance().compareTo(amount) < 0) {
            throw new RuntimeException("余额不足");
        }
        user.setWalletBalance(user.getWalletBalance().subtract(amount));
        userRepository.save(user);

        WalletRecord record = new WalletRecord();
        record.setUserId(userId);
        record.setType(type != null ? type : "deduct");
        record.setAmount(amount);
        record.setReason(reason);
        record.setRelatedUserId(relatedUserId);
        walletRecordRepository.save(record);
    }

    public List<WalletRecord> getWalletRecords(Long userId) {
        return walletRecordRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    public List<WalletRecord> getAllWalletRecords() {
        return walletRecordRepository.findAllByOrderByCreatedAtDesc();
    }

    @Transactional
    public User updateNickname(Long userId, String nickname) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("用户不存在"));
        user.setNickname(nickname);
        return userRepository.save(user);
    }
}
