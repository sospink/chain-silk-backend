package com.fisco.traces.domain.customized;

import com.fisco.traces.domain.CusProcessReport;
import com.fisco.traces.domain.CusTrans;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PrintTraceInfo {

    public String  productId;     // 关联的商品ID
    public String  stepName;      // 步骤（印染）
    public String  color;         // 印染颜色
    public String  printPattern;  // 印染图案
    public String  description;   // 印染过程详细
    public String  producerName;  // 加工厂商
    public String  status;        // 状态（如"未开始"/"完成"）
    public String  printDyeingTime;   // 织造时间

    private CusProcessReport cusProcessReport;

    private CusTrans cusTrans;
}
