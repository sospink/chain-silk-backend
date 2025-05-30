package com.fisco.traces.mapper.silk;

import com.fisco.traces.domain.silk.MachingCheckInfo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface MachingCheckInfoMapper {
    // 插入一条机器检查信息
    int insert(MachingCheckInfo machingCheckInfo);

    // 根据 ID 删除机器检查信息
    int deleteById(Integer id);

    // 更新机器检查信息
    int update(MachingCheckInfo machingCheckInfo);

    // 根据 ID 查询机器检查信息
    MachingCheckInfo selectById(Integer id);

    // 查询所有机器检查信息
    List<MachingCheckInfo> selectAll();
}
