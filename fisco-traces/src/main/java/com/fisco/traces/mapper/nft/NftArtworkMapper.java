package com.fisco.traces.mapper.nft;

import com.fisco.traces.domain.nft.NftArtwork;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * NFT艺术品Mapper接口
 */
@Mapper
public interface NftArtworkMapper {

    /**
     * 新增NFT艺术品
     * @param nftArtwork NFT艺术品实体
     * @return 受影响的行数
     */
    int insertNftArtwork(NftArtwork nftArtwork);

    /**
     * 根据ID删除NFT艺术品
     * @param id NFT艺术品ID
     * @return 受影响的行数
     */
    int deleteNftArtworkById(String id);

    /**
     * 更新NFT艺术品
     * @param nftArtwork NFT艺术品实体
     * @return 受影响的行数
     */
    int updateNftArtwork(NftArtwork nftArtwork);

    /**
     * 根据ID查询NFT艺术品
     * @param id NFT艺术品ID
     * @return NFT艺术品实体
     */
    NftArtwork selectNftArtworkById(String id);

    /**
     * 根据系列查询NFT艺术品列表
     * @param series 系列名称
     * @return NFT艺术品列表
     */
    List<NftArtwork> selectNftArtworkBySeries(String series);

    /**
     * 根据创作者地址查询NFT艺术品列表
     * @param creatorAddress 创作者地址
     * @return NFT艺术品列表
     */
    List<NftArtwork> selectNftArtworkByCreatorAddress(String creatorAddress);

    /**
     * 查询所有NFT艺术品（分页）
     * @param offset 偏移量
     * @param limit 限制数量
     * @return NFT艺术品列表
     */
    List<NftArtwork> selectAllNftArtworks(@Param("offset") int offset, @Param("limit") int limit);

    /**
     * 根据状态查询NFT艺术品列表
     * @param status 状态（0=未上链，1=已上链，2=上链失败）
     * @return NFT艺术品列表
     */
    List<NftArtwork> selectNftArtworkByStatus(Integer status);

    /**
     * 获取排行榜（按 ranking 升序，取前 N 条）
     * - 仅依赖 ranking 字段（交易等行为会更新 ranking）
     * - 默认排除已销毁（status=3）
     *
     * @param limit 返回条数
     * @return NFT艺术品列表
     */
    List<NftArtwork> selectTopNftArtworkByRanking(@Param("limit") int limit);

    /**
     * 统计NFT艺术品总数
     * @return 总数
     */
    int countNftArtworks();

    /**
     * 根据状态统计NFT艺术品数量
     * @param status 状态
     * @return 数量
     */
    int countNftArtworksByStatus(Integer status);
}
