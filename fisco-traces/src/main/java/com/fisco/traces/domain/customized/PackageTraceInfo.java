package com.fisco.traces.domain.customized;

import com.fisco.traces.domain.CusProcessReport;
import com.fisco.traces.domain.CusTrans;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PackageTraceInfo {
    public String productId;        // 关联的商品ID
    public String stepName;         // 步骤（包装）
    public String packageMaterial;  // 包装材料（如"瓦楞纸箱"）
    public String logisticsCode;    // 物流单号（如"SF123456789"）
    public String description;      // 包装过程详细
    public String producerName;     // 加工厂商
    public String status;           // 状态（如"未开始"/"完成"）
    public String packagTime;       // 织造时间

    private CusProcessReport cusProcessReport;

    private CusTrans cusTrans;
}
