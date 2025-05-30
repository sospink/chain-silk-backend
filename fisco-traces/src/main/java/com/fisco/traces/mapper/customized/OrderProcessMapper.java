package com.fisco.traces.mapper.customized;

import com.fisco.traces.domain.vo.SupplierProcessVo;

import java.util.List;

public interface OrderProcessMapper {

    List<SupplierProcessVo> selectOptimalSuppliers();
}
