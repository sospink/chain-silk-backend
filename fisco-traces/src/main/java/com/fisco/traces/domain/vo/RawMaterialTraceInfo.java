package com.fisco.traces.domain.vo;


import com.fisco.traces.domain.CusProcessReport;
import com.fisco.traces.domain.CusTrans;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RawMaterialTraceInfo {
    public String productId;     // 关联的商品ID
    public String stepName;      // 步骤（织造）
    public String batchNumber;   // 生产批次号
    public String materialType;  // 原料类型
    public String materialSource;// 原料来源
    public String quality;       // 质量等级
    public String result;        // 检验结果
    public String status;        // 状态（如"采购中"/"已完成"）
    public String purchaseTime;  // 采购时间

    private CusProcessReport cusProcessReport;

    private CusTrans cusTrans;
}
