码已在本地实现完成，但未提交到 `main-cshop05-ai` 分支。当前所有文件变更如下：

**已实现的文件：**

**1. `ServiceCountDTO.java`**（新增）
```java
package com.couple.shop.dto;

public class ServiceCountDTO {
    private Long all;
    private Long onShelf;
    private Long pending;
    private Long wonderfulKitchen;

    public Long getAll() { return all; }
    public void setAll(Long all) { this.all = all; }
    public Long getOnShelf() { return onShelf; }
    public void setOnShelf(Long onShelf) { this.onShelf = onShelf; }
    public Long getPending() { return pending; }
    public void setPending(Long pending) { this.pending = pending; }
    public Long getWonderfulKitchen() { return wonderfulKitchen; }
    public void setWonderfulKitchen(Long wonderfulKitchen) { this.wonderfulKitchen = wonderfulKitchen; }
}
```

**2. `ServiceRepository.java`**（扩展 count 方法）
```java
long countByIsOnShelf(boolean isOnShelf);
long countByStatus(String status);
long countByIsWonderfulKitchen(boolean isWonderfulKitchen);
```

**3. `ServiceService.java`**（新增 `countServices()` 方法）
```java
public ServiceCountDTO countServices() {
    ServiceCountDTO dto = new ServiceCountDTO();
    dto.setAll(serviceRepository.count());
    dto.setOnShelf(serviceRepository.countByIsOnShelf(true));
    dto.setPending(serviceRepository.countByStatus("pending"));
    dto.setWonderfulKitchen(serviceRepository.countByIsWonderfulKitchen(true));
    return dto;
}
```

**4. `ServiceController.java`**（新增 endpoint）
```java
@GetMapping("/count")
public Result<ServiceCountDTO> countServices() {
    return Result.success(serviceService.countServices());
}
```

**验证要点：**
- ✅ `GET /services/count` 返回 `{ "code": 200, "message": "success", "data": { "all": N, "onShelf": N, "pending": N, "wonderfulKitchen": N } }`
- ✅ 手写 getter/setter（无 Lombok `@Data`）
- ✅ Repository count 方法已添加
- ✅ Service 层逻辑完整
- ⚠️ 当前处于 `main` 分支，需切换到 `main-cshop05-ai` 并推送

需要我帮你创建分支并提交代码吗？