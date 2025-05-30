package com.fisco.traces.domain.silk;

public class Worm {
    private String wormId;

    private String wormName;

    private String createTime;
    private String wormType;
    private String farmingPlace;
    private String farmerId;
    private String feedType;
    private String startDate;
    private String hatchingPeriod;
    private String moltingPeriod;
    private String harvestDate;

    // 省略 getter 和 setter 方法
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

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getWormName() {
        return wormName;
    }

    public void setWormName(String wormName) {
        this.wormName = wormName;
    }
}