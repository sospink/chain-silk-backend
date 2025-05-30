package com.fisco.traces.mapper.silk;

import com.fisco.traces.domain.silk.OperationRecord;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface OperationRecordMapper {
    // 插入一条操作记录
    int insert(OperationRecord operationRecord);

    // 根据 ID 删除操作记录
    int deleteById(Integer id);

    // 更新操作记录
    int update(OperationRecord operationRecord);

    // 根据 ID 查询操作记录
    OperationRecord selectById(Integer id);

    List<OperationRecord> queryOperationByCropsId(String cropsId);

    // 查询所有操作记录
    List<OperationRecord> selectAll();
}
