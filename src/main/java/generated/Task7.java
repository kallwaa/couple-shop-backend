ow I'll generate all the code files:码已生成完成，涉及 4 个文件的改动：

---

**1. 新增 `dto/ServiceStatsVO.java`**
```java
package com.couple.shop.dto;

public class ServiceStatsVO {
    private Long total;
    private Long boyfriendCount;
    private Long girlfriendCount;
    // getters / setters / constructor
}
```

**2. `repository/ServiceRepository.java`** — 新增 3 个统计查询方法：
```java
@Query("... WHERE u.gender = '男'") Long countByBoyfriend();
@Query("... WHERE u.gender = '女'") Long countByGirlfriend();
@Query("SELECT COUNT(s) FROM ServiceEntity s") Long countTotal();
```

**3. `service/ServiceService.java`** — 新增：
```java
public ServiceStatsVO getServiceStatsByGender() {
    Long total = serviceRepository.countTotal();
    Long boyfriendCount = serviceRepository.countByBoyfriend();
    Long girlfriendCount = serviceRepository.countByGirlfriend();
    return new ServiceStatsVO(total, boyfriendCount, girlfriendCount);
}
```

**4. `controller/ServiceController.java`** — 新增接口：
```java
@GetMapping("/stats/by-gender")
public Result<ServiceStatsVO> getStatsByGender() {
    return Result.success(serviceService.getServiceStatsByGender());
}
```

**接口：** `GET /services/stats/by-gender`  
**响应：**
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "total": 10,
    "boyfriendCount": 4,
    "girlfriendCount": 6
  }
}
```

需要我帮你提交到 `main-cshop04-ai` 分支吗？