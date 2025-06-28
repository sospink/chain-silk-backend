package com.fisco.traces.domain.customized;

import com.fisco.traces.domain.CusProcessReport;
import com.fisco.traces.domain.CusTrans;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.checkerframework.checker.units.qual.A;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WeavingTraceInfo {
    public String  productId;     // 关联的商品ID
    public String  stepName;      // 步骤（织造）
    public String  yarnType;      // 织造类型
    public String  description;   // 织造过程详细
    public String  producerName;  // 加工厂商
    public String  status;        // 状态（如"未开始"/"完成"）
    public String  weavingTime;   // 织造时间

    private CusProcessReport cusProcessReport;
    private CusTrans cusTrans;
}
