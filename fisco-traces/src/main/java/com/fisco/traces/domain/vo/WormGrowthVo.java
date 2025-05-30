package com.fisco.traces.domain.vo;

public class WormGrowthVo {
    private String farmerId;

    private String createTime;
    private String wormId;
    private String growthId;
    private String temperature;
    private String humidness;
    private String illumination;
    private String growthStage;
    private String picturePath;
    private String notes;

    public String getFarmerId() {
        return farmerId;
    }

    public void setFarmerId(String farmerId) {
        this.farmerId = farmerId;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getWormId() {
        return wormId;
    }

    public void setWormId(String wormId) {
        this.wormId = wormId;
    }

    public String getGrowthId() {
        return growthId;
    }

    public void setGrowthId(String growthId) {
        this.growthId = growthId;
    }

    public String getTemperature() {
        return temperature;
    }

    public void setTemperature(String temperature) {
        this.temperature = temperature;
    }

    public String getHumidness() {
        return humidness;
    }

    public void setHumidness(String humidness) {
        this.humidness = humidness;
    }

    public String getIllumination() {
        return illumination;
    }

    public void setIllumination(String illumination) {
        this.illumination = illumination;
    }

    public String getGrowthStage() {
        return growthStage;
    }

    public void setGrowthStage(String growthStage) {
        this.growthStage = growthStage;
    }

    public String getPicturePath() {
        return picturePath;
    }

    public void setPicturePath(String picturePath) {
        this.picturePath = picturePath;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
