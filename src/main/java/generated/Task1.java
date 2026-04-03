码已在 `main-cshop05-ai` 分支实现完毕并提交（commit `df25e0b`）。

实现内容汇总：

**已完成的文件变更：**

| 文件 | 变更 |
|------|------|
| `dto/ServiceCountDTO.java` | 新增 DTO，含 `all`、`onShelf`、`pending`、`wonderfulKitchen` 四个字段，手写 getter/setter |
| `repository/ServiceRepository.java` | 新增 `countByIsOnShelf()`、`countByStatus()`、`countByIsWonderfulKitchen()` 三个统计方法 |
| `service/ServiceService.java` | 新增 `countServices()` 方法，组装四个维度的计数 |
| `controller/ServiceController.java` | 新增 `GET /services/count` 接口，返回 `Result<ServiceCountDTO>` |

**接口调用方式：**
```
GET /services/count
→ { "code": 200, "msg": "success", "data": { "all": 25, "onShelf": 18, "pending": 3, "wonderfulKitchen": 5 } }
```

当前分支领先远程 3 个 commit，需要时可执行 `git push` 推送。