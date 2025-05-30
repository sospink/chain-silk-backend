package com.fisco.traces.mapper.silk;

import com.fisco.traces.domain.silk.WormGrowth;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface WormGrowthMapper {

    /**
     * 新增蚕生长记录信息
     * @param wormGrowth 蚕生长记录信息实体
     * @return 受影响的行数
     */
    int insertWormGrowth(WormGrowth wormGrowth);

    /**
     * 根据生长记录 ID 删除蚕生长记录信息
     * @param growthId 生长记录 ID
     * @return 受影响的行数
     */
    int deleteWormGrowthById(String growthId);

    /**
     * 更新蚕生长记录信息
     * @param wormGrowth 蚕生长记录信息实体
     * @return 受影响的行数
     */
    int updateWormGrowth(WormGrowth wormGrowth);

    /**
     * 根据生长记录 ID 查询蚕生长记录信息
     * @param growthId 生长记录 ID
     * @return 蚕生长记录信息实体
     */
    WormGrowth selectWormGrowthById(String growthId);

    /**
     * 根据养蚕 ID 查询蚕生长记录信息列表
     * @param wormId 养蚕 ID
     * @return 蚕生长记录信息列表
     */
    List<WormGrowth> selectWormGrowthsByWormId(String wormId);

    /**
     * 查询所有蚕生长记录信息
     * @return 蚕生长记录信息列表
     */
    List<WormGrowth> selectAllWormGrowths();
}
