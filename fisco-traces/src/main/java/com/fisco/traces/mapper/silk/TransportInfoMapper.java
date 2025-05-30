package com.fisco.traces.mapper.silk;

import com.fisco.traces.domain.silk.TransportInfo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface TransportInfoMapper {
    // 插入一条运输信息
    int insert(TransportInfo transportInfo);

    // 根据 ID 删除运输信息
    int deleteById(Integer id);

    // 更新运输信息
    int update(TransportInfo transportInfo);

    // 根据 ID 查询运输信息
    TransportInfo selectById(Integer id);

    // 查询所有运输信息
    List<TransportInfo> selectAll();
}
