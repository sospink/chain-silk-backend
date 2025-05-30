package com.fisco.traces.mapper.silk;

import com.fisco.traces.domain.silk.Worm;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface WormMapper {

    /**
     * 新增养蚕信息
     * @param worm 养蚕信息实体
     * @return 受影响的行数
     */
    int insertWorm(Worm worm);

    /**
     * 根据养蚕 ID 删除养蚕信息
     * @param wormId 养蚕 ID
     * @return 受影响的行数
     */
    int deleteWormById(String wormId);

    /**
     * 更新养蚕信息
     * @param worm 养蚕信息实体
     * @return 受影响的行数
     */
    int updateWorm(Worm worm);

    /**
     * 根据养蚕 ID 查询养蚕信息
     * @param wormId 养蚕 ID
     * @return 养蚕信息实体
     */
    Worm selectWormById(String wormId);

    /**
     * 查询所有养蚕信息
     * @return 养蚕信息列表
     */
    List<Worm> selectAllWorms();
}
