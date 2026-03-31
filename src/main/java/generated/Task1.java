计文档中的变更已经实现。当前 `EntertainmentRecordController.java` 与设计文档完全一致：

**已变更的接口（符合设计）：**

| 接口 | 状态 |
|------|------|
| `GET /entertainment` | ✅ 已移除 `userId`，返回全量 |
| `GET /entertainment/visited` | ✅ 已移除 `userId`，返回所有已访问 |
| `GET /entertainment/unvisited` | ✅ 已移除 `userId`，返回所有未访问 |
| `GET /entertainment/search` | ✅ 已移除 `userId`，全量搜索 |
| `GET /entertainment/rating/average` | ✅ 保留 `userId`（聚合统计） |

变更仅涉及 `EntertainmentRecordController.java`（1 个文件，+4/-17 行），Service/Repository/Entity 均无修改。

当前代码在 `main` 分支，有 1 个未推送 commit。需要我做什么？

1. **推送到远程 `main` 分支**
2. **创建并推送 `main-cshop01-ai` 分支**（设计文档指定的分支名）
3. **其他操作**