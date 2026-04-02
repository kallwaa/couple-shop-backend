据仓库代码检查，**cshop03 功能已在当前分支实现**。最新提交记录显示：

```
cc34ec4 cshop03: 新增服务数量统计接口 GET /services/count
```

完整实现如下：

---

**1. ServiceCountDTO.java**
```java
package com.couple.shop.dto;

public class ServiceCountDTO {
    private long total;
    private long boyfriendCount;
    private long girlfriendCount;

    public ServiceCountDTO() {}

    public ServiceCountDTO(long total, long boyfriendCount, long girlfriendCount) {
        this.total = total;
        this.boyfriendCount = boyfriendCount;
        this.girlfriendCount = girlfriendCount;
    }

    public long getTotal() { return total; }
    public void setTotal(long total) { this.total = total; }
    public long getBoyfriendCount() { return boyfriendCount; }
    public void setBoyfriendCount(long boyfriendCount) { this.boyfriendCount = boyfriendCount; }
    public long getGirlfriendCount() { return girlfriendCount; }
    public void setGirlfriendCount(long girlfriendCount) { this.girlfriendCount = girlfriendCount; }
}
```

---

**2. ServiceRepository.java**（新增方法）
```java
@Query("SELECT COUNT(s) FROM ServiceEntity s WHERE s.publisherId IN " +
       "(SELECT u.id FROM com.couple.shop.entity.User u WHERE u.gender = :gender)")
long countByPublisherGender(String gender);
```

---

**3. ServiceService.java**（新增方法）
```java
public ServiceCountDTO getServiceCountStatistics() {
    long total = serviceRepository.count();
    long boyfriendCount = serviceRepository.countByPublisherGender("male");
    long girlfriendCount = serviceRepository.countByPublisherGender("female");
    return new ServiceCountDTO(total, boyfriendCount, girlfriendCount);
}
```

---

**4. ServiceController.java**（新增端点）
```java
@GetMapping("/count")
public Result<ServiceCountDTO> getServiceCount() {
    return Result.success(serviceService.getServiceCountStatistics());
}
```

---

**接口说明**

| 项目 | 值 |
|------|-----|
| URL | `GET /services/count` |
| 返回示例 | `{"code":200,"msg":"success","data":{"total":10,"boyfriendCount":6,"girlfriendCount":4}}` |
| 统计逻辑 | `total` = 所有服务数量；`boyfriendCount` = publisher gender="male" 的服务数；`girlfriendCount` = publisher gender="female" 的服务数 |