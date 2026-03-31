package com.couple.shop.controller;

import com.couple.shop.config.Result;
import com.couple.shop.entity.FoodShop;
import com.couple.shop.service.FoodShopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/food-shops")
public class FoodShopController {

    @Autowired
    private FoodShopService foodShopService;

    @GetMapping
    public Result<List<FoodShop>> getAll(@RequestParam(required = false) Long userId) {
        if (userId != null) {
            return Result.success(foodShopService.getAllFoodShops(userId));
        }
        return Result.success(foodShopService.getAllFoodShops());
    }

    @GetMapping("/visited")
    public Result<List<FoodShop>> getVisited(@RequestParam(required = false) Long userId) {
        if (userId != null) {
            return Result.success(foodShopService.getVisitedFoodShops(userId));
        }
        return Result.success(foodShopService.getVisitedFoodShops());
    }

    @GetMapping("/unvisited")
    public Result<List<FoodShop>> getUnvisited(@RequestParam(required = false) Long userId) {
        if (userId != null) {
            return Result.success(foodShopService.getUnvisitedFoodShops(userId));
        }
        return Result.success(foodShopService.getUnvisitedFoodShops());
    }

    @GetMapping("/{id}")
    public Result<FoodShop> getById(@PathVariable Long id) {
        return Result.success(foodShopService.getFoodShopById(id));
    }

    @GetMapping("/search")
    public Result<List<FoodShop>> search(@RequestParam Long userId, @RequestParam String keyword) {
        return Result.success(foodShopService.searchFoodShops(userId, keyword));
    }

    @GetMapping("/rating/average")
    public Result<Double> getAverageRating(@RequestParam Long userId) {
        Double avg = foodShopService.getAverageRating(userId);
        return Result.success(avg != null ? avg : 0.0);
    }

    @PostMapping
    public Result<FoodShop> create(@ModelAttribute FoodShop shop,
                                    @RequestParam(required = false) MultipartFile photo) throws IOException {
        return Result.success(foodShopService.createFoodShop(shop, photo));
    }

    @PutMapping("/{id}")
    public Result<FoodShop> update(@PathVariable Long id, @ModelAttribute FoodShop shop,
                                    @RequestParam(required = false) MultipartFile photo) throws IOException {
        return Result.success(foodShopService.updateFoodShop(id, shop, photo));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        foodShopService.deleteFoodShop(id);
        return Result.success("删除成功", null);
    }
}
