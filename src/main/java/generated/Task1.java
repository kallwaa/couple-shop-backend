码变更已完成并提交。当前 `EntertainmentRecordController.java` 已按设计文档修改：

**已完成的变更：**

| 接口 | 变更 |
|------|------|
| `GET /entertainment` | ✅ 移除 `userId` 参数，始终返回全量 |
| `GET /entertainment/visited` | ✅ 移除 `userId` 参数，返回所有已访问 |
| `GET /entertainment/unvisited` | ✅ 移除 `userId` 参数，返回所有未访问 |
| `GET /entertainment/search` | ✅ 移除 `userId` 参数，全量搜索 |
| `GET /entertainment/rating/average` | ✅ **保留** `userId`（聚合统计需用到） |

**变更范围极小：** 仅修改 `EntertainmentRecordController.java`（-17 行，+4 行）
**无需修改：** Service / Repository / Entity

当前代码：
```java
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
```

如需推送代码，请运行 `git push`。