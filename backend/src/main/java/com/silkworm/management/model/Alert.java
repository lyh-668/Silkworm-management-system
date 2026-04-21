package com.silkworm.management.model;

public class Alert {
    private Long id;
    private String type;
    private String level;
    private String message;
    private Long batchId;
    private String batchInfo;
    private String detail;

    public Alert() {}

    public Alert(Long id, String type, String level, String message, Long batchId, String batchInfo, String detail) {
        this.id = id;
        this.type = type;
        this.level = level;
        this.message = message;
        this.batchId = batchId;
        this.batchInfo = batchInfo;
        this.detail = detail;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public Long getBatchId() { return batchId; }
    public void setBatchId(Long batchId) { this.batchId = batchId; }
    public String getBatchInfo() { return batchInfo; }
    public void setBatchInfo(String batchInfo) { this.batchInfo = batchInfo; }
    public String getDetail() { return detail; }
    public void setDetail(String detail) { this.detail = detail; }
}
