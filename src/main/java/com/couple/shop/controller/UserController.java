package com.couple.shop.controller;

import com.couple.shop.config.Result;
import com.couple.shop.entity.User;
import com.couple.shop.entity.WalletRecord;
import com.couple.shop.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public Result<User> login(@RequestBody User user) {
        return userService.login(user.getUsername(), user.getPassword())
                .map(Result::success)
                .orElse(Result.error("用户名或密码错误"));
    }

    @GetMapping
    public Result<List<User>> getAllUsers() {
        return Result.success(userService.getAllUsers());
    }

    @GetMapping("/{id}")
    public Result<User> getUserById(@PathVariable Long id) {
        return userService.getUserById(id)
                .map(Result::success)
                .orElse(Result.error("用户不存在"));
    }

    @PostMapping("/{id}/wallet/add")
    public Result<User> addWalletBalance(@PathVariable Long id, @RequestParam BigDecimal amount,
                                         @RequestParam(defaultValue = "add") String type,
                                         @RequestParam(required = false) Long relatedUserId) {
        User user = userService.addWalletBalance(id, amount, type, relatedUserId);
        return Result.success("余额增加成功", user);
    }

    @PostMapping("/{id}/wallet/deduct")
    public Result<Void> deductWalletBalance(@PathVariable Long id, @RequestParam BigDecimal amount,
                                             @RequestParam String reason,
                                             @RequestParam(required = false) String type,
                                             @RequestParam(required = false) Long relatedUserId) {
        userService.deductWalletBalance(id, amount, reason, type, relatedUserId);
        return Result.success("余额扣除成功", null);
    }

    @GetMapping("/{id}/wallet/records")
    public Result<List<WalletRecord>> getWalletRecords(@PathVariable Long id) {
        return Result.success(userService.getWalletRecords(id));
    }

    @GetMapping("/wallet/records")
    public Result<List<WalletRecord>> getAllWalletRecords() {
        return Result.success(userService.getAllWalletRecords());
    }

    @PutMapping("/{id}/nickname")
    public Result<User> updateNickname(@PathVariable Long id, @RequestParam String nickname) {
        return Result.success(userService.updateNickname(id, nickname));
    }
}
