package com.couple.shop.dto;

public class ServiceStatsVO {
    private Long total;
    private Long boyfriendCount;
    private Long girlfriendCount;

    public ServiceStatsVO() {}

    public ServiceStatsVO(Long total, Long boyfriendCount, Long girlfriendCount) {
        this.total = total;
        this.boyfriendCount = boyfriendCount;
        this.girlfriendCount = girlfriendCount;
    }

    public Long getTotal() { return total; }
    public void setTotal(Long total) { this.total = total; }
    public Long getBoyfriendCount() { return boyfriendCount; }
    public void setBoyfriendCount(Long boyfriendCount) { this.boyfriendCount = boyfriendCount; }
    public Long getGirlfriendCount() { return girlfriendCount; }
    public void setGirlfriendCount(Long girlfriendCount) { this.girlfriendCount = girlfriendCount; }
}
