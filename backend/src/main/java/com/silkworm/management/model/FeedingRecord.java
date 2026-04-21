package com.silkworm.management.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class FeedingRecord {
    private Long id;
    @NotNull
    private Long batchId;
    @NotBlank
    private String feedDate;
    @NotNull
    private Double leafWeight;

    public FeedingRecord() {}

    public FeedingRecord(Long id, Long batchId, String feedDate, Double leafWeight) {
        this.id = id;
        this.batchId = batchId;
        this.feedDate = feedDate;
        this.leafWeight = leafWeight;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getBatchId() { return batchId; }
    public void setBatchId(Long batchId) { this.batchId = batchId; }
    public String getFeedDate() { return feedDate; }
    public void setFeedDate(String feedDate) { this.feedDate = feedDate; }
    public Double getLeafWeight() { return leafWeight; }
    public void setLeafWeight(Double leafWeight) { this.leafWeight = leafWeight; }
}
