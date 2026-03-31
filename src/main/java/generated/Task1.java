码已经按照设计文档完成了修改。当前代码状态：

**Controller** — `userId` 参数已移除：
- `getAll()` → 调用 `getAllRecords()`
- `getVisited()` → 调用 `getVisitedRecords()`  
- `getUnvisited()` → 调用 `getUnvisitedRecords()`
- `search(keyword)` → 调用 `searchAllRecords(keyword)`
- `getAverageRating(userId)` → **保留** `userId` 参数

**Service** — 同时保留两组方法（无参版本供 Controller 调用，带 `userId` 版本备用）

**Repository** — 已有所有需要的方法

变更范围与设计文档一致。如需我检查其他文件或进行其他修改，请告知。