package com.couple.shop.service;

import com.couple.shop.entity.SnackItem;
import com.couple.shop.entity.SnackOrder;
import com.couple.shop.repository.SnackItemRepository;
import com.couple.shop.repository.SnackOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;

@Service
public class SnackService {

    @Autowired
    private SnackItemRepository snackItemRepository;

    @Autowired
    private SnackOrderRepository snackOrderRepository;

    @Autowired
    private UserService userService;

    public List<SnackItem> getAllItems() {
        return snackItemRepository.findAllByOrderByCreatedAtDesc();
    }

    public List<SnackItem> getEnabledItems() {
        return snackItemRepository.findByEnabledTrueOrderByCreatedAtDesc();
    }

    public List<SnackItem> getItemsByOwner(Long ownerId) {
        return snackItemRepository.findByOwnerIdOrderByCreatedAtDesc(ownerId);
    }

    public SnackItem getItemById(Long id) {
        return snackItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("商品不存在"));
    }

    public SnackItem createItem(SnackItem item) {
        return snackItemRepository.save(item);
    }

    public SnackItem updateItem(Long id, SnackItem item) {
        SnackItem existing = getItemById(id);
        if (item.getSnackName() != null) existing.setSnackName(item.getSnackName());
        if (item.getPrice() != null) existing.setPrice(item.getPrice());
        if (item.getEnabled() != null) existing.setEnabled(item.getEnabled());
        return snackItemRepository.save(existing);
    }

    public void deleteItem(Long id) {
        snackItemRepository.deleteById(id);
    }

    public List<SnackOrder> getAllOrders() {
        return snackOrderRepository.findAllByOrderByCreatedAtDesc();
    }

    public List<SnackOrder> getOrdersByUser(Long userId) {
        return snackOrderRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    @Transactional
    public SnackOrder createOrder(Long userId, Long snackId, Integer quantity) {
        SnackItem item = getItemById(snackId);
        BigDecimal totalAmount = item.getPrice().multiply(BigDecimal.valueOf(quantity));
        // 扣除余额
        userService.deductWalletBalance(userId, totalAmount, "购买零食", "deduct", null);
        SnackOrder order = new SnackOrder();
        order.setUserId(userId);
        order.setSnackId(snackId);
        order.setQuantity(quantity);
        return snackOrderRepository.save(order);
    }
}
