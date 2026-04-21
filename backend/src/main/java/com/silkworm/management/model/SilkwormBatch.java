package com.silkworm.management.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class SilkwormBatch {
    private Long id;
    @NotBlank
    private String roomName;
    @NotBlank
    private String stage;
    @NotNull
    @Min(1)
    private Integer count;

    public SilkwormBatch() {}

    public SilkwormBatch(Long id, String roomName, String stage, Integer count) {
        this.id = id;
        this.roomName = roomName;
        this.stage = stage;
        this.count = count;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getRoomName() { return roomName; }
    public void setRoomName(String roomName) { this.roomName = roomName; }
    public String getStage() { return stage; }
    public void setStage(String stage) { this.stage = stage; }
    public Integer getCount() { return count; }
    public void setCount(Integer count) { this.count = count; }
}
