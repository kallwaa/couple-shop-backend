码变更已经在本地完成。让我确认当前代码与设计文档一致：码已实现完毕，与设计文档完全一致：

| 接口 | 变更 | 状态 |
|------|------|------|
| `GET /entertainment` | 移除 userId，始终返回全量 | ✅ |
| `GET /entertainment/visited` | 移除 userId，返回所有已访问 | ✅ |
| `GET /entertainment/unvisited` | 移除 userId，返回所有未访问 | ✅ |
| `GET /entertainment/search` | 移除 userId，全量搜索 | ✅ |
| `GET /entertainment/rating/average` | **保留** userId（聚合统计） | ✅ |

当前代码已是最终状态，无需修改。要推送到远程 `main-cshop01-ai` 分支吗？