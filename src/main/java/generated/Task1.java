前 workspace 中的 `EntertainmentRecordController.java` 已是正确实现（commit 19df6da），完整代码如下：

```java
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
    public Result<List<EntertainmentRecord>> getAll() {
        return Result.success(entertainmentRecordService.getAllRecords());
    }

    @GetMapping("/visited")
    public Result<List<EntertainmentRecord>> getVisited() {
        return Result.success(entertainmentRecordService.getVisitedRecords());
    }

    @GetMapping("/unvisited")
    public Result<List<EntertainmentRecord>> getUnvisited() {
        return Result.success(entertainmentRecordService.getUnvisitedRecords());
    }

    @GetMapping("/search")
    public Result<List<EntertainmentRecord>> search(@RequestParam String keyword) {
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
```

**变更摘要：**

| 接口 | 变更 |
|------|------|
| `GET /entertainment` | 移除 `userId` 参数，调用 `getAllRecords()` |
| `GET /entertainment/visited` | 移除 `userId` 参数，调用 `getVisitedRecords()` |
| `GET /entertainment/unvisited` | 移除 `userId` 参数，调用 `getUnvisitedRecords()` |
| `GET /entertainment/search` | 移除 `userId` 参数，调用 `searchAllRecords(keyword)` |
| `GET /entertainment/rating/average` | **保留** `userId`（聚合统计需用到） |