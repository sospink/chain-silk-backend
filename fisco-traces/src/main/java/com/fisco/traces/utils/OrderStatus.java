package com.fisco.traces.utils;

public enum OrderStatus {
    MATERIAL_PURCHASING("原料采购中"),
    WEAVING("打样中"),
    DYEING("绣制中"),
    SEWING("定型中"),
    PACKAGING("包装中"),
    SHIPPED("已发货");

    public final String STATUS;

    OrderStatus(String status) {
        this.STATUS = status;
    }

    @Override
    public String toString() {
        return STATUS;
    }
}
