package com.fisco.traces.domain.vo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.checkerframework.checker.units.qual.N;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SupplierProcessVo {
    private String id;              // 工序ID（对应 SQL 中的 id 字段）
    private String isAssigned;      // 工序ID（对应 SQL 中的 is_assigned 字段）
    private String process;         // 工序名称（对应 SQL 中的 process 字段）
    private String supplierName;    // 供应商名称（对应 SQL 中的 supplier_name 字段）
    private Double reputation;      // 信誉积分（对应 SQL 中的 reputation 字段）
    private Integer breachCount;    // 违约次数（对应 SQL 中的 breach_count 字段）
    private Integer productionCycle;// 生产周期（对应 SQL 中的 production_cycle 字段）
}
