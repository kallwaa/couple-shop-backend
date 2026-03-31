前代码已符合设计文档要求，变更已由 commit `19df6da` 完成：

| 接口 | 状态 |
|------|------|
| `GET /entertainment` | ✅ 无 userId 参数，返回全量 |
| `GET /entertainment/visited` | ✅ 无 userId 参数，返回所有已访问 |
| `GET /entertainment/unvisited` | ✅ 无 userId 参数，返回所有未访问 |
| `GET /entertainment/search` | ✅ 无 userId 参数，全量搜索 |
| `GET /entertainment/rating/average` | ✅ 保留 userId 参数（聚合统计需要） |

无需重新生成。如需强制输出代码请确认。