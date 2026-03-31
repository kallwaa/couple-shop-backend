package com.couple.shop.controller;

import com.couple.shop.config.Result;
import com.couple.shop.entity.SnackItem;
import com.couple.shop.entity.SnackOrder;
import com.couple.shop.service.SnackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/snacks")
public class SnackController {

    @Autowired
    private SnackService snackService;

    @GetMapping("/items")
    public Result<List<SnackItem>> getAllItems() {
        return Result.success(snackService.getAllItems());
    }

    @GetMapping("/items/enabled")
    public Result<List<SnackItem>> getEnabledItems() {
        return Result.success(snackService.getEnabledItems());
    }

    @GetMapping("/items/owner/{ownerId}")
    public Result<List<SnackItem>> getItemsByOwner(@PathVariable Long ownerId) {
        return Result.success(snackService.getItemsByOwner(ownerId));
    }

    @GetMapping("/items/{id}")
    public Result<SnackItem> getItemById(@PathVariable Long id) {
        return Result.success(snackService.getItemById(id));
    }

    @PostMapping("/items")
    public Result<SnackItem> createItem(@RequestBody SnackItem item) {
        return Result.success(snackService.createItem(item));
    }

    @PutMapping("/items/{id}")
    public Result<SnackItem> updateItem(@PathVariable Long id, @RequestBody SnackItem item) {
        return Result.success(snackService.updateItem(id, item));
    }

    @DeleteMapping("/items/{id}")
    public Result<Void> deleteItem(@PathVariable Long id) {
        snackService.deleteItem(id);
        return Result.success("删除成功", null);
    }

    @GetMapping("/orders")
    public Result<List<SnackOrder>> getAllOrders() {
        return Result.success(snackService.getAllOrders());
    }

    @GetMapping("/orders/user/{userId}")
    public Result<List<SnackOrder>> getOrdersByUser(@PathVariable Long userId) {
        return Result.success(snackService.getOrdersByUser(userId));
    }

    @PostMapping("/orders")
    public Result<SnackOrder> createOrder(@RequestParam Long userId,
                                          @RequestParam Long snackId,
                                          @RequestParam(defaultValue = "1") Integer quantity) {
        return Result.success(snackService.createOrder(userId, snackId, quantity));
    }
}
