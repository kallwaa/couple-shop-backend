ow I have all the context. Let me generate the code:证一下最终代码：成，变更汇总：

| 文件 | 变更 |
|------|------|
| `dto/ServiceCountDTO.java` | **新建** — 含 `all`、`onShelf`、`pending`、`wonderfulKitchen`（手写 getter/setter） |
| `repository/ServiceRepository.java` | 新增 3 个 count 方法：`countByIsOnShelf`、`countByStatus`、`countByIsWonderfulKitchen` |
| `service/ServiceService.java` | 新增 `countServices()` 方法 |
| `controller/ServiceController.java` | 新增 `GET /services/count` 端点 |

接口：`GET /services/count` → `{ "code": 200, "message": "success", "data": { "all": N, "onShelf": N, "pending": N, "wonderfulKitchen": N } }`