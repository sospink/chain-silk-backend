package com.fisco.traces.domain.vo;

public class WormVo {

    private String createTime;
    private String wormId;
    private String wormType;
    private String farmingPlace;
    private String farmerId;

    private String farmerTel;
    private String feedType;
    private String startDate;
    private String hatchingPeriod;
    private String moltingPeriod;
    private String harvestDate;
    private String userName;

    private String wormName;

    private Integer status;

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

    public String getWormType() {
        return wormType;
    }

    public void setWormType(String wormType) {
        this.wormType = wormType;
    }

    public String getFarmingPlace() {
        return farmingPlace;
    }

    public void setFarmingPlace(String farmingPlace) {
        this.farmingPlace = farmingPlace;
    }

    public String getFarmerId() {
        return farmerId;
    }

    public void setFarmerId(String farmerId) {
        this.farmerId = farmerId;
    }

    public String getFeedType() {
        return feedType;
    }

    public void setFeedType(String feedType) {
        this.feedType = feedType;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getHatchingPeriod() {
        return hatchingPeriod;
    }

    public void setHatchingPeriod(String hatchingPeriod) {
        this.hatchingPeriod = hatchingPeriod;
    }

    public String getMoltingPeriod() {
        return moltingPeriod;
    }

    public void setMoltingPeriod(String moltingPeriod) {
        this.moltingPeriod = moltingPeriod;
    }

    public String getHarvestDate() {
        return harvestDate;
    }

    public void setHarvestDate(String harvestDate) {
        this.harvestDate = harvestDate;
    }

    public String getWormName() {
        return wormName;
    }

    public void setWormName(String wormName) {
        this.wormName = wormName;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getFarmerTel() {
        return farmerTel;
    }

    public void setFarmerTel(String farmerTel) {
        this.farmerTel = farmerTel;
    }
}
