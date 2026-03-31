码已符合设计文档要求。当前实现已按设计文档完成修改：

**EntertainmentRecordController.java** - 已移除 `userId` 参数：
- `getAll()` → 直接调用 `entertainmentRecordService.getAllRecords()`
- `getVisited()` → 直接调用 `entertainmentRecordService.getVisitedRecords()`
- `getUnvisited()` → 直接调用 `entertainmentRecordService.getUnvisitedRecords()`
- `search(keyword)` → 直接调用 `entertainmentRecordService.searchAllRecords(keyword)`
- `getAverageRating(userId)` → **保留** `userId` 参数（聚合统计需要）

**EntertainmentRecordService.java** - 保留无参方法供 Controller 调用：
- `getAllRecords()` → `findAllByOrderByCreatedAtDesc()`
- `getVisitedRecords()` → `findByIsVisitedOrderByVisitedAtDesc(true)`
- `getUnvisitedRecords()` → `findByIsVisitedOrderByCreatedAtDesc(false)`
- `searchAllRecords(keyword)` → `searchAllByKeyword(keyword)`

**EntertainmentRecordRepository.java** - 保留所有方法（含 userId 筛选的方法保留备用）

代码已是最新状态，无需额外修改。