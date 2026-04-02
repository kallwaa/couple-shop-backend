package com.couple.shop.controller;

import com.couple.shop.config.Result;
import com.couple.shop.dto.ServiceStatsVO;
import com.couple.shop.entity.ServiceEntity;
import com.couple.shop.service.ServiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/services")
public class ServiceController {

    @Autowired
    private ServiceService serviceService;

    @GetMapping
    public Result<List<ServiceEntity>> getAll() {
        return Result.success(serviceService.getAll());
    }

    @GetMapping("/publisher/{publisherId}")
    public Result<List<ServiceEntity>> getByPublisher(@PathVariable Long publisherId) {
        return Result.success(serviceService.getByPublisher(publisherId));
    }

    @GetMapping("/status/{status}")
    public Result<List<ServiceEntity>> getByStatus(@PathVariable String status) {
        return Result.success(serviceService.getByStatus(status));
    }

    @GetMapping("/pending-review")
    public Result<List<ServiceEntity>> getPendingReview(@RequestParam Long reviewerId) {
        return Result.success(serviceService.getPendingReview(reviewerId));
    }

    @GetMapping("/on-shelf")
    public Result<List<ServiceEntity>> getOnShelf() {
        return Result.success(serviceService.getOnShelf());
    }

    @GetMapping("/wonderful-kitchen")
    public Result<List<ServiceEntity>> getWonderfulKitchen() {
        return Result.success(serviceService.getWonderfulKitchen());
    }

    @GetMapping("/{id}")
    public Result<ServiceEntity> getById(@PathVariable Long id) {
        return Result.success(serviceService.getById(id));
    }

    @PostMapping
    public Result<ServiceEntity> create(@RequestBody ServiceEntity service) {
        return Result.success(serviceService.create(service));
    }

    @PutMapping("/{id}")
    public Result<ServiceEntity> update(@PathVariable Long id, @RequestBody ServiceEntity service) {
        return Result.success(serviceService.update(id, service));
    }

    @PostMapping("/{id}/review")
    public Result<ServiceEntity> review(@PathVariable Long id,
                                       @RequestParam Long reviewerId,
                                       @RequestParam boolean approved,
                                       @RequestParam(required = false) String comment) {
        return Result.success(serviceService.review(id, reviewerId, approved, comment));
    }

    @PutMapping("/{id}/shelf")
    public Result<ServiceEntity> toggleShelf(@PathVariable Long id, @RequestParam boolean onShelf) {
        return Result.success(serviceService.toggleOnShelf(id, onShelf));
    }

    @PutMapping("/{id}/wonderful-kitchen")
    public Result<ServiceEntity> toggleWonderfulKitchen(@PathVariable Long id, @RequestParam boolean wonderful) {
        return Result.success(serviceService.toggleWonderfulKitchen(id, wonderful));
    }

    @GetMapping("/stats/by-gender")
    public Result<ServiceStatsVO> getStatsByGender() {
        return Result.success(serviceService.getServiceStatsByGender());
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        serviceService.delete(id);
        return Result.success("删除成功", null);
    }
}
