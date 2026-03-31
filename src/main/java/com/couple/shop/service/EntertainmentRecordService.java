package com.couple.shop.service;

import com.couple.shop.entity.EntertainmentRecord;
import com.couple.shop.repository.EntertainmentRecordRepository;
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
public class EntertainmentRecordService {

    @Autowired
    private EntertainmentRecordRepository entertainmentRecordRepository;

    public List<EntertainmentRecord> getAllRecords(Long userId) {
        return entertainmentRecordRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    public List<EntertainmentRecord> getAllRecords() {
        return entertainmentRecordRepository.findAllByOrderByCreatedAtDesc();
    }

    public List<EntertainmentRecord> getVisitedRecords(Long userId) {
        return entertainmentRecordRepository.findByUserIdAndIsVisitedOrderByVisitedAtDesc(userId, true);
    }

    public List<EntertainmentRecord> getVisitedRecords() {
        return entertainmentRecordRepository.findByIsVisitedOrderByVisitedAtDesc(true);
    }

    public List<EntertainmentRecord> getUnvisitedRecords(Long userId) {
        return entertainmentRecordRepository.findByUserIdAndIsVisitedOrderByVisitedAtDesc(userId, false);
    }

    public List<EntertainmentRecord> getUnvisitedRecords() {
        return entertainmentRecordRepository.findByIsVisitedOrderByCreatedAtDesc(false);
    }

    public List<EntertainmentRecord> searchRecords(Long userId, String keyword) {
        return entertainmentRecordRepository.searchByKeyword(userId, keyword);
    }

    public List<EntertainmentRecord> searchAllRecords(String keyword) {
        return entertainmentRecordRepository.searchAllByKeyword(keyword);
    }

    public List<EntertainmentRecord> getByCategory(String category) {
        return entertainmentRecordRepository.findByCategoryOrderByCreatedAtDesc(category);
    }

    public EntertainmentRecord getById(Long id) {
        return entertainmentRecordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("记录不存在"));
    }

    public EntertainmentRecord create(EntertainmentRecord record, MultipartFile photo) throws IOException {
        if (photo != null && !photo.isEmpty()) {
            record.setPhoto(savePhoto(photo));
        }
        return entertainmentRecordRepository.save(record);
    }

    public EntertainmentRecord update(Long id, EntertainmentRecord record, MultipartFile photo) throws IOException {
        EntertainmentRecord existing = getById(id);
        if (record.getName() != null) existing.setName(record.getName());
        if (record.getCategory() != null) existing.setCategory(record.getCategory());
        if (record.getAddress() != null) existing.setAddress(record.getAddress());
        if (record.getRating() != null) existing.setRating(record.getRating());
        if (record.getIsVisited() != null) existing.setIsVisited(record.getIsVisited());
        if (record.getReview() != null) existing.setReview(record.getReview());
        if (photo != null && !photo.isEmpty()) {
            existing.setPhoto(savePhoto(photo));
        }
        return entertainmentRecordRepository.save(existing);
    }

    public void delete(Long id) {
        entertainmentRecordRepository.deleteById(id);
    }

    public Double getAverageRating(Long userId) {
        return entertainmentRecordRepository.findAverageRatingByUserId(userId);
    }

    private String savePhoto(MultipartFile file) throws IOException {
        String uploadDir = "./uploads/";
        Files.createDirectories(Paths.get(uploadDir));
        String filename = UUID.randomUUID() + "_" + file.getOriginalFilename();
        Path filePath = Paths.get(uploadDir, filename);
        Files.write(filePath, file.getBytes());
        return "/uploads/" + filename;
    }
}
