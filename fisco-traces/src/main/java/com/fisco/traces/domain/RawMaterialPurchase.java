package com.fisco.traces.domain;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class RawMaterialPurchase {

    private String orderId;

    private String batchNumber;

    private String materialType;

    private String materialSource;

    private String quality;

    private String result;

    private String purchaseTime;

    private String imageUrl;

    private String operator;
}
