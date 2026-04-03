/**
 * AI 代码生成汇总
 * 任务: cshop05
 * 分支: main-cshop05-ai
 * 生成文件数: 0
 * 生成时间: 2026-04-03T10:52:55.640906208
 */

// === AI 原始输出 ===
看一下项目里现有的代码风格再生成。ontroller、Service、Repository 都已有统计逻辑，唯一缺的是 `ServiceCountDTO`。

```json
{
  "files": [
    {
      "path": "com/couple/shop/dto/ServiceCountDTO.java",
      "content": "package com.couple.shop.dto;\
\
public class ServiceCountDTO {\
    private Long all;\
    private Long onShelf;\
    private Long pending;\
    private Long wonderfulKitchen;\
\
    public ServiceCountDTO() {}\
\
    public ServiceCountDTO(Long all, Long onShelf, Long pending, Long wonderfulKitchen) {\
        this.all = all;\
        this.onShelf = onShelf;\
        this.pending = pending;\
        this.wonderfulKitchen = wonderfulKitchen;\
    }\
\
    public Long getAll() { return all; }\
    public void setAll(Long all) { this.all = all; }\
    public Long getOnShelf() { return onShelf; }\
    public void setOnShelf(Long onShelf) { this.onShelf = onShelf; }\
    public Long getPending() { return pending; }\
    public void setPending(Long pending) { this.pending = pending; }\
    public Long getWonderfulKitchen() { return wonderfulKitchen; }\
    public void setWonderfulKitchen(Long wonderfulKitchen) { this.wonderfulKitchen = wonderfulKitchen; }\
}\
"
    }
  ]
}
```

---

**⚠️ 注意：代码评审发现一个问题**

Controller、Service、Repository 里已经写好了统计相关代码，但 `ServiceCountDTO` 类不存在——**编译会报错**。以上 JSON 就是唯一需要补的文件，创建 `src/main/java/com/couple/shop/dto/ServiceCountDTO.java` 即可。

DTO 的 4 个字段（`all`、`onShelf`、`pending`、`wonderfulKitchen`）与 ServiceService 中 `countServices()` 的组装逻辑完全对应，字段名和类型保持一致。