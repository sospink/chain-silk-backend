package com.fisco.traces.mapper.silk;

import com.fisco.traces.domain.silk.ProductionInfo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ProductionInfoMapper {
    // 插入生产基本信息
    int insert(ProductionInfo productionInfo);

    // 根据 ID 删除生产基本信息
    int deleteById(Integer id);

    // 更新生产基本信息
    int update(ProductionInfo productionInfo);

    // 根据 ID 查询生产基本信息
    ProductionInfo selectByCropsId(String cropsId);

    // 查询所有生产基本信息
    List<ProductionInfo> selectAll();
}
