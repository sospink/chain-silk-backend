package com.fisco.traces.domain;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.checkerframework.checker.units.qual.A;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RawMaterialPurchase {
    private String productId;

    private String batchNumber;

    private String materialType;

    private String materialSource;

    private String quality;

    private String result;

    private String purchaseTime;
}
