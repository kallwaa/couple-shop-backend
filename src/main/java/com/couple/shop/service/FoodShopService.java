package com.couple.shop.service;

import com.couple.shop.entity.FoodShop;
import com.couple.shop.repository.FoodShopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@Service
public class FoodShopService {

    @Autowired
    private FoodShopRepository foodShopRepository;

    public List<FoodShop> getAllFoodShops(Long userId) {
        return foodShopRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    public List<FoodShop> getAllFoodShops() {
        return foodShopRepository.findAllByOrderByCreatedAtDesc();
    }

    public List<FoodShop> getVisitedFoodShops(Long userId) {
        return foodShopRepository.findByUserIdAndIsVisitedOrderByVisitedAtDesc(userId, true);
    }

    public List<FoodShop> getVisitedFoodShops() {
        return foodShopRepository.findByIsVisitedOrderByVisitedAtDesc(true);
    }

    public List<FoodShop> getUnvisitedFoodShops(Long userId) {
        return foodShopRepository.findByUserIdAndIsVisitedOrderByVisitedAtDesc(userId, false);
    }

    public List<FoodShop> getUnvisitedFoodShops() {
        return foodShopRepository.findByIsVisitedOrderByCreatedAtDesc(false);
    }

    public FoodShop getFoodShopById(Long id) {
        return foodShopRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("店铺不存在"));
    }

    public List<FoodShop> searchFoodShops(Long userId, String keyword) {
        return foodShopRepository.searchByKeyword(userId, keyword);
    }

    public FoodShop createFoodShop(FoodShop shop, MultipartFile photo) throws IOException {
        if (photo != null && !photo.isEmpty()) {
            shop.setPhoto(savePhoto(photo));
        }
        return foodShopRepository.save(shop);
    }

    public FoodShop updateFoodShop(Long id, FoodShop shop, MultipartFile photo) throws IOException {
        FoodShop existing = getFoodShopById(id);
        if (shop.getShopName() != null) existing.setShopName(shop.getShopName());
        if (shop.getCategory() != null) existing.setCategory(shop.getCategory());
        if (shop.getAddress() != null) existing.setAddress(shop.getAddress());
        if (shop.getPhone() != null) existing.setPhone(shop.getPhone());
        if (shop.getRating() != null) existing.setRating(shop.getRating());
        if (shop.getIsVisited() != null) existing.setIsVisited(shop.getIsVisited());
        if (shop.getReview() != null) existing.setReview(shop.getReview());
        if (photo != null && !photo.isEmpty()) {
            existing.setPhoto(savePhoto(photo));
        }
        return foodShopRepository.save(existing);
    }

    public void deleteFoodShop(Long id) {
        foodShopRepository.deleteById(id);
    }

    public Double getAverageRating(Long userId) {
        return foodShopRepository.findAverageRatingByUserId(userId);
    }

    public String savePhoto(MultipartFile file) throws IOException {
        String uploadDir = "./uploads/";
        Files.createDirectories(Paths.get(uploadDir));
        String filename = UUID.randomUUID() + "_" + file.getOriginalFilename();
        Path filePath = Paths.get(uploadDir, filename);
        Files.write(filePath, file.getBytes());
        return "/uploads/" + filename;
    }
}
