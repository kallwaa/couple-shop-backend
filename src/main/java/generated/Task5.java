码已经存在于 `main-cshop2-ai` 分支：

**ServiceController.java** (已新增):
```java
@GetMapping("/count")
public Result<Long> count() {
    return Result.success(serviceService.countServices());
}
```

**ServiceService.java** (已新增):
```java
public Long countServices() {
    return serviceRepository.count();
}
```

如需我检查其他改动或推送到远程，请告知。