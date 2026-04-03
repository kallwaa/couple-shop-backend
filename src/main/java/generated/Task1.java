``java
// ServiceCountDTO.java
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

```java
// ServiceRepository.java (新增方法)
public interface ServiceRepository extends JpaRepository<ServiceEntity, Long> {
    List<ServiceEntity> findByPublisherId(Long publisherId);
    List<ServiceEntity> findByReviewerIdAndStatus(Long reviewerId, String status);
    List<ServiceEntity> findByStatus(String status);
    List<ServiceEntity> findByStatusAndPublisherId(String status, Long publisherId);
    List<ServiceEntity> findAllByOrderByCreatedAtDesc();
    List<ServiceEntity> findByIsOnShelfTrue();
    List<ServiceEntity> findByIsWonderfulKitchenTrueAndIsOnShelfTrue();

    // 新增统计方法
    long countByIsOnShelf(boolean isOnShelf);
    long countByStatus(String status);
    long countByIsWonderfulKitchen(boolean isWonderfulKitchen);
}
```

```java
// ServiceService.java (新增方法)
public ServiceCountDTO countServices() {
    ServiceCountDTO dto = new ServiceCountDTO();
    dto.setAll(serviceRepository.count());
    dto.setOnShelf(serviceRepository.countByIsOnShelf(true));
    dto.setPending(serviceRepository.countByStatus("pending"));
    dto.setWonderfulKitchen(serviceRepository.countByIsWonderfulKitchen(true));
    return dto;
}
```

```java
// ServiceController.java (新增端点)
@GetMapping("/count")
public Result<ServiceCountDTO> countServices() {
    return Result.success(serviceService.countServices());
}
```