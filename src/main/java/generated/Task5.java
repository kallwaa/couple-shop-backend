``java
// ServiceService.java - 新增方法
public long count() {
    return serviceRepository.count();
}
```

```java
// ServiceController.java - 新增接口
@GetMapping("/count")
public Result<Long> count() {
    return Result.success(serviceService.count());
}
```

完整改动：

**ServiceService.java**
```java
@Autowired
private ServiceRepository serviceRepository;

// ... 现有方法 ...

public long count() {
    return serviceRepository.count();
}
```

**ServiceController.java**
```java
@GetMapping("/count")
public Result<Long> count() {
    return Result.success(serviceService.count());
}
```