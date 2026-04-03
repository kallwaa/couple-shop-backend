/**
 * AI 代码生成汇总
 * 任务: cshop06
 * 分支: main-cshop06-ai
 * 生成文件数: 0
 * 生成时间: 2026-04-03T11:04:16.722183058
 */

// === AI 原始输出 ===

  "files": [
    {
      "path": "com/couple/shop/controller/ServiceController.java",
      "content": "package com.couple.shop.controller;\
\
import com.couple.shop.config.Result;\
import com.couple.shop.entity.ServiceEntity;\
import com.couple.shop.service.ServiceService;\
import org.springframework.beans.factory.annotation.Autowired;\
import org.springframework.web.bind.annotation.*;\
import java.util.List;\
\
@RestController\
@RequestMapping(\"/services\")\
public class ServiceController {\
\
    @Autowired\
    private ServiceService serviceService;\
\
    @GetMapping\
    public Result<List<ServiceEntity>> getAll() {\
        return Result.success(serviceService.getAll());\
    }\
\
    @GetMapping(\"/count\")\
    public Result<Long> count() {\
        return Result.success(serviceService.count());\
    }\
\
    @GetMapping(\"/publisher/{publisherId}\")\
    public Result<List<ServiceEntity>> getByPublisher(@PathVariable Long publisherId) {\
        return Result.success(serviceService.getByPublisher(publisherId));\
    }\
\
    @GetMapping(\"/status/{status}\")\
    public Result<List<ServiceEntity>> getByStatus(@PathVariable String status) {\
        return Result.success(serviceService.getByStatus(status));\
    }\
\
    @GetMapping(\"/pending-review\")\
    public Result<List<ServiceEntity>> getPendingReview(@RequestParam Long reviewerId) {\
        return Result.success(serviceService.getPendingReview(reviewerId));\
    }\
\
    @GetMapping(\"/on-shelf\")\
    public Result<List<ServiceEntity>> getOnShelf() {\
        return Result.success(serviceService.getOnShelf());\
    }\
\
    @GetMapping(\"/wonderful-kitchen\")\
    public Result<List<ServiceEntity>> getWonderfulKitchen() {\
        return Result.success(serviceService.getWonderfulKitchen());\
    }\
\
    @GetMapping(\"/{id}\")\
    public Result<ServiceEntity> getById(@PathVariable Long id) {\
        return Result.success(serviceService.getById(id));\
    }\
\
    @PostMapping\
    public Result<ServiceEntity> create(@RequestBody ServiceEntity service) {\
        return Result.success(serviceService.create(service));\
    }\
\
    @PutMapping(\"/{id}\")\
    public Result<ServiceEntity> update(@PathVariable Long id, @RequestBody ServiceEntity service) {\
        return Result.success(serviceService.update(id, service));\
    }\
\
    @PostMapping(\"/{id}/review\")\
    public Result<ServiceEntity> review(@PathVariable Long id,\
                                       @RequestParam Long reviewerId,\
                                       @RequestParam boolean approved,\
                                       @RequestParam(required = false) String comment) {\
        return Result.success(serviceService.review(id, reviewerId, approved, comment));\
    }\
\
    @PutMapping(\"/{id}/shelf\")\
    public Result<ServiceEntity> toggleShelf(@PathVariable Long id, @RequestParam boolean onShelf) {\
        return Result.success(serviceService.toggleOnShelf(id, onShelf));\
    }\
\
    @PutMapping(\"/{id}/wonderful-kitchen\")\
    public Result<ServiceEntity> toggleWonderfulKitchen(@PathVariable Long id, @RequestParam boolean wonderful) {\
        return Result.success(serviceService.toggleWonderfulKitchen(id, wonderful));\
    }\
\
    @DeleteMapping(\"/{id}\")\
    public Result<Void> delete(@PathVariable Long id) {\
        serviceService.delete(id);\
        return Result.success(\"删除成功\", null);\
    }\
}\
"
    },
    {
      "path": "com/couple/shop/service/ServiceService.java",
      "content": "package com.couple.shop.service;\
\
import com.couple.shop.entity.ServiceEntity;\
import com.couple.shop.repository.ServiceRepository;\
import org.springframework.beans.factory.annotation.Autowired;\
import org.springframework.stereotype.Service;\
import java.util.List;\
\
@Service\
public class ServiceService {\
\
    @Autowired\
    private ServiceRepository serviceRepository;\
\
    public List<ServiceEntity> getAll() {\
        return serviceRepository.findAllByOrderByCreatedAtDesc();\
    }\
\
    public long count() {\
        return serviceRepository.count();\
    }\
\
    public List<ServiceEntity> getByPublisher(Long publisherId) {\
        return serviceRepository.findByPublisherId(publisherId);\
    }\
\
    public List<ServiceEntity> getByStatus(String status) {\
        return serviceRepository.findByStatus(status);\
    }\
\
    public List<ServiceEntity> getPendingReview(Long reviewerId) {\
        return serviceRepository.findByReviewerIdAndStatus(reviewerId, \"pending\");\
    }\
\
    public List<ServiceEntity> getOnShelf() {\
        return serviceRepository.findByIsOnShelfTrue();\
    }\
\
    public List<ServiceEntity> getWonderfulKitchen() {\
        return serviceRepository.findByIsWonderfulKitchenTrueAndIsOnShelfTrue();\
    }\
\
    public ServiceEntity getById(Long id) {\
        return serviceRepository.findById(id)\
                .orElseThrow(() -> new RuntimeException(\"服务不存在\"));\
    }\
\
    public ServiceEntity create(ServiceEntity service) {\
        service.setStatus(\"pending\");\
        return serviceRepository.save(service);\
    }\
\
    public ServiceEntity update(Long id, ServiceEntity service) {\
        ServiceEntity existing = getById(id);\
        if (service.getTitle() != null) existing.setTitle(service.getTitle());\
        if (service.getDescription() != null) existing.setDescription(service.getDescription());\
        if (service.getPrice() != null) existing.setPrice(service.getPrice());\
        return serviceRepository.save(existing);\
    }\
\
    public ServiceEntity review(Long id, Long reviewerId, boolean approved, String comment) {\
        ServiceEntity service = getById(id);\
        service.setReviewerId(reviewerId);\
        service.setReviewComment(comment);\
        service.setStatus(approved ? \"approved\" : \"rejected\");\
        return serviceRepository.save(service);\
    }\
\
    public ServiceEntity toggleOnShelf(Long id, Boolean onShelf) {\
        ServiceEntity service = getById(id);\
        service.setIsOnShelf(onShelf);\
        return serviceRepository.save(service);\
    }\
\
    public ServiceEntity toggleWonderfulKitchen(Long id, Boolean wonderful) {\
        ServiceEntity service = getById(id);\
        service.setIsWonderfulKitchen(wonderful);\
        return serviceRepository.save(service);\
    }\
\
    public void delete(Long id) {\
        serviceRepository.deleteById(id);\
    }\
}\
"
    }
  ]
}