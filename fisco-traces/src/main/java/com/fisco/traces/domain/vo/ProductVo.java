package com.fisco.traces.domain.vo;

public class ProductVo {
    private String productId;

    private String cropsId;

    private String farmerNickName;

    private String farmerTel;

    private String farmerDept;

    private String productName;

    private String time;

    private Integer retailerReceiveStatus;

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public Integer getRetailerReceiveStatus() {
        return retailerReceiveStatus;
    }

    public void setRetailerReceiveStatus(Integer retailerReceiveStatus) {
        this.retailerReceiveStatus = retailerReceiveStatus;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getCropsId() {
        return cropsId;
    }

    public void setCropsId(String cropsId) {
        this.cropsId = cropsId;
    }

    public String getFarmerNickName() {
        return farmerNickName;
    }

    public void setFarmerNickName(String farmerNickName) {
        this.farmerNickName = farmerNickName;
    }

    public String getFarmerTel() {
        return farmerTel;
    }

    public void setFarmerTel(String farmerTel) {
        this.farmerTel = farmerTel;
    }

    public String getFarmerDept() {
        return farmerDept;
    }

    public void setFarmerDept(String farmerDept) {
        this.farmerDept = farmerDept;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }
}
