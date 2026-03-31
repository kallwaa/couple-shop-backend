码已经按照设计文档 `cshop01-设计文档.md` 修改完成。

**当前状态确认：**

| 接口 | 现状 | 符合设计 |
|------|------|----------|
| `GET /entertainment` | 无 userId 参数，返回全量 | ✓ |
| `GET /entertainment/visited` | 无 userId 参数，返回全量已访问 | ✓ |
| `GET /entertainment/unvisited` | 无 userId 参数，返回全量未访问 | ✓ |
| `GET /entertainment/search` | 无 userId 参数，全量搜索 | ✓ |
| `GET /entertainment/rating/average` | 保留 userId 参数 | ✓ |
| `POST/PUT/DELETE` | 行为不变 | ✓ |

**已变更的文件：**

1. `EntertainmentRecordController.java` — 已移除 userId 查询参数
2. `EntertainmentRecordService.java` — 保留无参方法，同时保留有参方法供其他调用方使用
3. `EntertainmentRecordRepository.java` — 新增 `findAllByOrderByCreatedAtDesc()`、`findByIsVisitedOrderByVisitedAtDesc()`、`findByIsVisitedOrderByCreatedAtDesc()`、`searchAllByKeyword()` 等无 userId 筛选的方法

代码已是最新状态，无需再次生成。