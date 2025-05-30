package com.fisco.traces.domain.silk;

public class CopyrightRegistration {
    private  Integer copyrightRegistrationNum;
    private  String createTime;
    private  String owner;
    private  String idCard;
    private  String copyrightWork;
    private  String phone;
    private  String copyrightWorkName;
    private  String status;
    private  String hash;

    public Integer getCopyrightRegistrationNum() {
        return copyrightRegistrationNum;
    }

    public void setCopyrightRegistrationNum(Integer copyrightRegistrationNum) {
        this.copyrightRegistrationNum = copyrightRegistrationNum;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public String getIdCard() {
        return idCard;
    }

    public void setIdCard(String idCard) {
        this.idCard = idCard;
    }

    public String getCopyrightWork() {
        return copyrightWork;
    }

    public void setCopyrightWork(String copyrightWork) {
        this.copyrightWork = copyrightWork;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCopyrightWorkName() {
        return copyrightWorkName;
    }

    public void setCopyrightWorkName(String copyrightWorkName) {
        this.copyrightWorkName = copyrightWorkName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getHash() {
        return hash;
    }

    public void setHash(String hash) {
        this.hash = hash;
    }
}
