package com.couple.shop.controller;

import com.couple.shop.config.Result;
import com.couple.shop.entity.BankConfig;
import com.couple.shop.service.BankService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/bank")
public class BankController {

    @Autowired
    private BankService bankService;

    @GetMapping("/configs")
    public Result<List<BankConfig>> getAllConfigs() {
        return Result.success(bankService.getAllConfigs());
    }

    @GetMapping("/configs/{key}")
    public Result<BankConfig> getConfig(@PathVariable String key) {
        return bankService.getConfigByKey(key)
                .map(Result::success)
                .orElse(Result.error("配置不存在"));
    }

    @PostMapping("/configs")
    public Result<BankConfig> createConfig(@RequestBody BankConfig config) {
        return Result.success(bankService.createConfig(config));
    }

    @PutMapping("/configs/{id}")
    public Result<BankConfig> updateConfig(@PathVariable Long id, @RequestBody BankConfig config) {
        return Result.success(bankService.updateConfig(id, config));
    }

    @PostMapping("/reward")
    public Result<Void> reward(@RequestParam Long fromUserId,
                               @RequestParam Long toUserId,
                               @RequestParam BigDecimal amount,
                               @RequestParam String reason) {
        bankService.processReward(fromUserId, toUserId, amount, reason);
        return Result.success("奖励成功", null);
    }

    @PostMapping("/fine")
    public Result<Void> fine(@RequestParam Long userId,
                             @RequestParam BigDecimal amount,
                             @RequestParam String reason) {
        bankService.processFine(userId, amount, reason);
        return Result.success("罚款成功", null);
    }
}
