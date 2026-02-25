package com.fisco.traces.service.handle.nft;

import com.fisco.traces.domain.dto.nft.NftArtworkCreateReq;
import com.fisco.traces.domain.dto.nft.NftTransferReq;
import com.fisco.traces.domain.nft.NftArtwork;

import java.util.List;

/**
 * NFT艺术品Service接口
 */
public interface NftArtworkService {

    /**
     * 创建NFT艺术品（先存数据库，再同步合约）
     * @param createReq 创建请求
     * @return 是否成功
     */
    Boolean createNftArtwork(NftArtworkCreateReq createReq);

    /**
     * 根据ID查询NFT艺术品
     * @param id NFT艺术品ID
     * @return NFT艺术品实体
     */
    NftArtwork getNftArtworkById(String id);

    /**
     * 根据系列查询NFT艺术品列表
     * @param series 系列名称
     * @return NFT艺术品列表
     */
    List<NftArtwork> getNftArtworkBySeries(String series);

    /**
     * 根据创作者地址查询NFT艺术品列表
     * @param creatorAddress 创作者地址
     * @return NFT艺术品列表
     */
    List<NftArtwork> getNftArtworkByCreatorAddress(String creatorAddress);

    /**
     * 分页查询所有NFT艺术品
     * @param pageNum 页码
     * @param pageSize 每页数量
     * @return NFT艺术品列表
     */
    List<NftArtwork> getAllNftArtworks(int pageNum, int pageSize);

    /**
     * 根据状态查询NFT艺术品列表
     * @param status 状态
     * @return NFT艺术品列表
     */
    List<NftArtwork> getNftArtworkByStatus(Integer status);

    /**
     * 转移NFT（调用合约transfer方法）
     * @param transferReq 转移请求
     * @return 是否成功
     */
    Boolean transferNftArtwork(NftTransferReq transferReq);

    /**
     * 销毁NFT（调用合约burn方法）
     * @param tokenId NFT艺术品ID
     * @return 是否成功（所有者地址从当前登录用户获取）
     */
    Boolean burnNftArtwork(String tokenId);

    /**
     * 上架NFT（更新状态为0）
     * @param id NFT艺术品ID
     * @return 是否成功
     */
    Boolean issueNftArtwork(String id);

    /**
     * 获取排行榜（前10名，按排名升序）
     * @return NFT艺术品列表
     */
    List<NftArtwork> getNftRanking();
}
