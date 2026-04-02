package com.couple.shop.service;

import com.couple.shop.entity.ServiceEntity;
import com.couple.shop.entity.User;
import com.couple.shop.repository.ServiceRepository;
import com.couple.shop.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ServiceService {

    @Autowired
    private ServiceRepository serviceRepository;

    @Autowired
    private UserRepository userRepository;

    public List<ServiceEntity> getAll() {
        return serviceRepository.findAllByOrderByCreatedAtDesc();
    }

    public List<ServiceEntity> getByPublisher(Long publisherId) {
        return serviceRepository.findByPublisherId(publisherId);
    }

    public List<ServiceEntity> getByStatus(String status) {
        return serviceRepository.findByStatus(status);
    }

    public List<ServiceEntity> getPendingReview(Long reviewerId) {
        return serviceRepository.findByReviewerIdAndStatus(reviewerId, "pending");
    }

    public List<ServiceEntity> getOnShelf() {
        return serviceRepository.findByIsOnShelfTrue();
    }

    public List<ServiceEntity> getWonderfulKitchen() {
        return serviceRepository.findByIsWonderfulKitchenTrueAndIsOnShelfTrue();
    }

    public ServiceEntity getById(Long id) {
        return serviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("服务不存在"));
    }

    public ServiceEntity create(ServiceEntity service) {
        service.setStatus("pending");
        return serviceRepository.save(service);
    }

    public ServiceEntity update(Long id, ServiceEntity service) {
        ServiceEntity existing = getById(id);
        if (service.getTitle() != null) existing.setTitle(service.getTitle());
        if (service.getDescription() != null) existing.setDescription(service.getDescription());
        if (service.getPrice() != null) existing.setPrice(service.getPrice());
        return serviceRepository.save(existing);
    }

    public ServiceEntity review(Long id, Long reviewerId, boolean approved, String comment) {
        ServiceEntity service = getById(id);
        service.setReviewerId(reviewerId);
        service.setReviewComment(comment);
        service.setStatus(approved ? "approved" : "rejected");
        return serviceRepository.save(service);
    }

    public ServiceEntity toggleOnShelf(Long id, Boolean onShelf) {
        ServiceEntity service = getById(id);
        service.setIsOnShelf(onShelf);
        return serviceRepository.save(service);
    }

    public ServiceEntity toggleWonderfulKitchen(Long id, Boolean wonderful) {
        ServiceEntity service = getById(id);
        service.setIsWonderfulKitchen(wonderful);
        return serviceRepository.save(service);
    }

    public void delete(Long id) {
        serviceRepository.deleteById(id);
    }

    public Map<String, Object> getServiceCountSummary() {
        List<ServiceEntity> allServices = serviceRepository.findAll();
        int totalCount = allServices.size();
        int boyfriendCount = 0;
        int girlfriendCount = 0;

        for (ServiceEntity service : allServices) {
            User publisher = userRepository.findById(service.getPublisherId()).orElse(null);
            if (publisher != null) {
                String gender = publisher.getGender();
                if ("male".equalsIgnoreCase(gender) || "男朋友".equals(gender)) {
                    boyfriendCount++;
                } else if ("female".equalsIgnoreCase(gender) || "女朋友".equals(gender)) {
                    girlfriendCount++;
                }
            }
        }

        Map<String, Object> summary = new HashMap<>();
        summary.put("totalCount", totalCount);
        summary.put("boyfriendCount", boyfriendCount);
        summary.put("girlfriendCount", girlfriendCount);
        return summary;
    }
}
