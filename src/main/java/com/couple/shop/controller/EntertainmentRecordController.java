package com.couple.shop.controller;

import com.couple.shop.config.Result;
import com.couple.shop.entity.EntertainmentRecord;
import com.couple.shop.service.EntertainmentRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/entertainment")
public class EntertainmentRecordController {

    @Autowired
    private EntertainmentRecordService entertainmentRecordService;

    @GetMapping
    public Result<List<EntertainmentRecord>> getAll(@RequestParam(required = false) Long userId) {
        if (userId != null) {
            return Result.success(entertainmentRecordService.getAllRecords(userId));
        }
        return Result.success(entertainmentRecordService.getAllRecords());
    }

    @GetMapping("/visited")
    public Result<List<EntertainmentRecord>> getVisited(@RequestParam(required = false) Long userId) {
        if (userId != null) {
            return Result.success(entertainmentRecordService.getVisitedRecords(userId));
        }
        return Result.success(entertainmentRecordService.getVisitedRecords());
    }

    @GetMapping("/unvisited")
    public Result<List<EntertainmentRecord>> getUnvisited(@RequestParam(required = false) Long userId) {
        if (userId != null) {
            return Result.success(entertainmentRecordService.getUnvisitedRecords(userId));
        }
        return Result.success(entertainmentRecordService.getUnvisitedRecords());
    }

    @GetMapping("/search")
    public Result<List<EntertainmentRecord>> search(@RequestParam(required = false) Long userId,
                                                   @RequestParam String keyword) {
        if (userId != null) {
            return Result.success(entertainmentRecordService.searchRecords(userId, keyword));
        }
        return Result.success(entertainmentRecordService.searchAllRecords(keyword));
    }

    @GetMapping("/category/{category}")
    public Result<List<EntertainmentRecord>> getByCategory(@PathVariable String category) {
        return Result.success(entertainmentRecordService.getByCategory(category));
    }

    @GetMapping("/{id}")
    public Result<EntertainmentRecord> getById(@PathVariable Long id) {
        return Result.success(entertainmentRecordService.getById(id));
    }

    @GetMapping("/rating/average")
    public Result<Double> getAverageRating(@RequestParam Long userId) {
        Double avg = entertainmentRecordService.getAverageRating(userId);
        return Result.success(avg != null ? avg : 0.0);
    }

    @PostMapping
    public Result<EntertainmentRecord> create(@ModelAttribute EntertainmentRecord record,
                                              @RequestParam(required = false) MultipartFile photo) throws IOException {
        return Result.success(entertainmentRecordService.create(record, photo));
    }

    @PutMapping("/{id}")
    public Result<EntertainmentRecord> update(@PathVariable Long id,
                                              @ModelAttribute EntertainmentRecord record,
                                              @RequestParam(required = false) MultipartFile photo) throws IOException {
        return Result.success(entertainmentRecordService.update(id, record, photo));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        entertainmentRecordService.delete(id);
        return Result.success("删除成功", null);
    }
}
