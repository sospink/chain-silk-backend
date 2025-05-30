package com.fisco.traces.mapper.silk;

import com.fisco.traces.domain.silk.RetailerReceiveInfo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface RetailerReceiveMapper {
    // 插入一条零售商信息
    int insert(RetailerReceiveInfo retailerInfo);

    // 根据 ID 删除零售商信息
    int deleteById(Integer id);

    // 更新零售商信息
    int update(RetailerReceiveInfo retailerInfo);

    // 根据 cropsId 查询零售商信息
    RetailerReceiveInfo selectByCropsId(String cropsId);

    // 根据 traceId 查询零售商信息
    RetailerReceiveInfo selectByTraceId(String traceId);

    // 查询所有零售商信息
    List<RetailerReceiveInfo> selectAll();

}
