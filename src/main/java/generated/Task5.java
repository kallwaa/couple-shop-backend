码已存在于本地修改中，完整实现如下：

**ServiceController.java** — 新增 `count()` 端点：
```java
@GetMapping("/count")
public Result<Long> count() {
    return Result.success(serviceService.countServices());
}
```

**ServiceService.java** — 新增 `countServices()` 方法：
```java
public Long countServices() {
    return serviceRepository.count();
}
```

**ServiceRepository** 继承自 `JpaRepository<ServiceEntity, Long>`，直接复用已有的 `count()` 方法，无需改动。

接口：`GET /services/count`，返回 `Result<Long>` 服务总数。