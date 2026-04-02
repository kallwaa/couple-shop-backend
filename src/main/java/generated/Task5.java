``java
// ServiceService.java 新增方法
public Long count() {
    return serviceRepository.count();
}

// ServiceController.java 新增接口
@GetMapping("/count")
public Result<Long> count() {
    return Result.success(serviceService.count());
}
```