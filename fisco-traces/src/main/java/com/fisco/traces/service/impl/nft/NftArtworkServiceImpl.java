package com.fisco.traces.service.impl.nft;

import com.alibaba.fastjson.JSONObject;
import com.fisco.common.core.domain.entity.SysUser;
import com.fisco.common.utils.SecurityUtils;
import com.fisco.common.utils.ServletUtils;
import com.fisco.framework.web.service.TokenService;
import com.fisco.traces.domain.dto.nft.NftArtworkCreateReq;
import com.fisco.traces.domain.dto.nft.NftTransferReq;
import com.fisco.traces.domain.nft.NftArtwork;
import com.fisco.traces.mapper.nft.NftArtworkMapper;
import com.fisco.traces.service.handle.nft.NftArtworkService;
import com.fisco.traces.utils.NftWebaseHttpUrl;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * NFT艺术品Service实现类
 */
@Service
@Log4j2
public class NftArtworkServiceImpl implements NftArtworkService {

    @Autowired
    private NftArtworkMapper nftArtworkMapper;

    @Autowired
    private TokenService tokenService;

    @Value("${system.nft.contract.owner.address}")
    private String ownerAddress;

    /**
     * 创建NFT艺术品
     * 流程：1. 先保存到数据库 2. 再同步到合约 3. 更新数据库交易哈希
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean createNftArtwork(NftArtworkCreateReq createReq) {
        try {
            // 1. 获取当前登录用户的区块链地址
            SysUser currentUser = tokenService.getLoginUser(ServletUtils.getRequest()).getUser();
            String creatorAddress = currentUser.getChainAddress();
            if (creatorAddress == null || creatorAddress.trim().isEmpty()) {
                // 如果 chainAddress 为空，尝试使用 chainAccount
                creatorAddress = currentUser.getChainAccount();
            }
            if (creatorAddress == null || creatorAddress.trim().isEmpty()) {
                log.error("当前用户未绑定区块链地址");
                throw new RuntimeException("当前用户未绑定区块链地址，请先绑定");
            }

            // 2. 生成ID（UUID，作为合约的tokenId）
            String id = UUID.randomUUID().toString().replace("-", "");
            
            // 3. 检查名称是否已存在
            NftArtwork existing = nftArtworkMapper.selectNftArtworkById(id);
            if (existing != null) {
                log.error("NFT艺术品ID已存在: {}", id);
                return false;
            }

            // 4. 构建实体对象
            NftArtwork nftArtwork = new NftArtwork();
            nftArtwork.setId(id);
            nftArtwork.setSeries(createReq.getSeries());
            nftArtwork.setName(createReq.getName());
            nftArtwork.setDescription(createReq.getDescription());
            nftArtwork.setPrice(createReq.getPrice());
            nftArtwork.setStock(createReq.getStock() != null ? createReq.getStock() : createReq.getTotalStock());
            nftArtwork.setTotalStock(createReq.getTotalStock());
            nftArtwork.setCreatorAddress(creatorAddress); // 使用当前登录用户的地址
            nftArtwork.setImageUrl(createReq.getImageUrl());
            nftArtwork.setCreateTime(new Date());
            nftArtwork.setCreateBy(SecurityUtils.getUsername());
            nftArtwork.setStatus(0); // 0=未上链
            nftArtwork.setRanking(99999); // 默认排名

            // 5. 先保存到数据库
            int result = nftArtworkMapper.insertNftArtwork(nftArtwork);
            if (result != 1) {
                log.error("保存NFT艺术品到数据库失败");
                return false;
            }

            // 6. 同步到合约（使用owner地址调用mint方法）
            String priceStr = createReq.getPrice() != null ? createReq.getPrice().toBigInteger().toString() : "0";
            String totalStockStr = createReq.getTotalStock() != null ? createReq.getTotalStock().toString() : "0";
            
            JSONObject contractResult = NftWebaseHttpUrl.mint(
                    ownerAddress,        // 使用owner地址调用
                    creatorAddress,      // 接收NFT的地址（当前登录用户的地址）
                    id,                  // tokenId（使用数据库ID）
                    createReq.getName(),
                    createReq.getSeries(),
                    createReq.getDescription(),
                    priceStr,
                    createReq.getImageUrl() != null ? createReq.getImageUrl() : "",
                    totalStockStr
            );

            // 7. 判断合约调用结果
            if (contractResult != null) {
                // 合约调用成功，更新数据库
                String transactionHash = contractResult.getString("transactionHash");
                nftArtwork.setTransactionHash(transactionHash);
                nftArtwork.setStatus(1); // 1=已上链
                nftArtworkMapper.updateNftArtwork(nftArtwork);
                log.info("NFT艺术品创建成功，ID: {}, 交易哈希: {}", id, transactionHash);
                return true;
            } else {
                // 合约调用失败，标记状态
                nftArtwork.setStatus(2); // 2=上链失败
                nftArtworkMapper.updateNftArtwork(nftArtwork);
                log.error("NFT艺术品合约调用失败，ID: {}", id);
                // 注意：这里不抛异常，因为数据库已保存，只是标记为失败状态
                // 如果需要回滚，可以抛出异常：throw new RuntimeException("合约调用失败");
                return false;
            }
        } catch (Exception e) {
            log.error("创建NFT艺术品异常", e);
            throw new RuntimeException("创建NFT艺术品失败: " + e.getMessage(), e);
        }
    }

    @Override
    public NftArtwork getNftArtworkById(String id) {
        return nftArtworkMapper.selectNftArtworkById(id);
    }

    @Override
    public List<NftArtwork> getNftArtworkBySeries(String series) {
        return nftArtworkMapper.selectNftArtworkBySeries(series);
    }

    @Override
    public List<NftArtwork> getNftArtworkByCreatorAddress(String creatorAddress) {
        return nftArtworkMapper.selectNftArtworkByCreatorAddress(creatorAddress);
    }

    @Override
    public List<NftArtwork> getAllNftArtworks(int pageNum, int pageSize) {
        int offset = (pageNum - 1) * pageSize;
        return nftArtworkMapper.selectAllNftArtworks(offset, pageSize);
    }

    @Override
    public List<NftArtwork> getNftArtworkByStatus(Integer status) {
        return nftArtworkMapper.selectNftArtworkByStatus(status);
    }

    /**
     * 转移NFT
     * 流程：1. 查询NFT 2. 获取当前登录用户地址 3. 调用合约transfer 4. 更新数据库
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean transferNftArtwork(NftTransferReq transferReq) {
        try {
            // 1. 获取当前登录用户的区块链地址（转出地址）
            SysUser currentUser = tokenService.getLoginUser(ServletUtils.getRequest()).getUser();
            String fromAddress = currentUser.getChainAddress();
            if (fromAddress == null || fromAddress.trim().isEmpty()) {
                fromAddress = currentUser.getChainAccount();
            }
            if (fromAddress == null || fromAddress.trim().isEmpty()) {
                log.error("当前用户未绑定区块链地址");
                throw new RuntimeException("当前用户未绑定区块链地址，请先绑定");
            }

            // 2. 查询NFT
            NftArtwork nftArtwork = nftArtworkMapper.selectNftArtworkById(transferReq.getTokenId());
            if (nftArtwork == null) {
                log.error("NFT艺术品不存在: {}", transferReq.getTokenId());
                return false;
            }

            // 3. 验证转移权限
            // 支持两种场景：
            // 1. 用户之间的转移：当前用户必须是NFT所有者
            // 2. 购买场景：从NFT的原所有者（creatorAddress）转移到购买者（toAddress）
            // 如果当前用户不是NFT所有者，但toAddress是当前用户的地址，则视为购买场景，允许转移
            boolean isOwner = fromAddress.equalsIgnoreCase(nftArtwork.getCreatorAddress());
            boolean isPurchase = !isOwner && transferReq.getToAddress().equalsIgnoreCase(fromAddress);
            
            if (!isOwner && !isPurchase) {
                log.error("当前用户不是NFT所有者，无法转移。当前用户: {}, NFT所有者: {}, 接收者: {}", 
                    fromAddress, nftArtwork.getCreatorAddress(), transferReq.getToAddress());
                throw new RuntimeException("当前用户不是NFT所有者，无法转移");
            }
            
            // 如果是购买场景，fromAddress应该是NFT的原所有者地址
            if (isPurchase) {
                fromAddress = nftArtwork.getCreatorAddress();
                log.info("购买场景：从NFT原所有者 {} 转移到购买者 {}", fromAddress, transferReq.getToAddress());
            }

            // 4. 调用合约transfer方法（使用owner地址调用）
            JSONObject contractResult = NftWebaseHttpUrl.transfer(
                    ownerAddress,           // 使用owner地址调用
                    fromAddress,            // 转出地址（当前登录用户）
                    transferReq.getToAddress(),  // 转入地址（接收者）
                    transferReq.getTokenId()     // tokenId
            );

            // 5. 判断合约调用结果
            if (contractResult != null) {
                // 合约调用成功，更新数据库
                nftArtwork.setCreatorAddress(transferReq.getToAddress()); // 更新所有者
                if (nftArtwork.getRanking() != null && nftArtwork.getRanking() > 0) {
                    nftArtwork.setRanking(nftArtwork.getRanking() - 1); // 排名减1
                }
                // 如果是购买场景，更新status为1（已拥有）
                if (isPurchase) {
                    nftArtwork.setStatus(1); // 1=已拥有
                    log.info("购买成功，NFT状态已更新为已拥有，ID: {}", transferReq.getTokenId());
                }
                nftArtworkMapper.updateNftArtwork(nftArtwork);
                log.info("NFT转移成功，ID: {}, 新所有者: {}", transferReq.getTokenId(), transferReq.getToAddress());
                return true;
            } else {
                log.error("NFT转移失败，合约调用失败，ID: {}", transferReq.getTokenId());
                return false;
            }
        } catch (Exception e) {
            log.error("转移NFT艺术品异常", e);
            throw new RuntimeException("转移NFT艺术品失败: " + e.getMessage(), e);
        }
    }

    /**
     * 销毁NFT
     * 流程：1. 查询NFT 2. 获取当前登录用户地址 3. 调用合约burn 4. 更新数据库状态
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean burnNftArtwork(String tokenId) {
        try {
            // 1. 获取当前登录用户的区块链地址
            SysUser currentUser = tokenService.getLoginUser(ServletUtils.getRequest()).getUser();
            String currentUserAddress = currentUser.getChainAddress();
            if (currentUserAddress == null || currentUserAddress.trim().isEmpty()) {
                currentUserAddress = currentUser.getChainAccount();
            }
            if (currentUserAddress == null || currentUserAddress.trim().isEmpty()) {
                log.error("当前用户未绑定区块链地址");
                throw new RuntimeException("当前用户未绑定区块链地址，请先绑定");
            }

            // 2. 查询NFT
            NftArtwork nftArtwork = nftArtworkMapper.selectNftArtworkById(tokenId);
            if (nftArtwork == null) {
                log.error("NFT艺术品不存在: {}", tokenId);
                return false;
            }

            // 3. 验证当前用户是否为NFT所有者
            if (!currentUserAddress.equalsIgnoreCase(nftArtwork.getCreatorAddress())) {
                log.error("当前用户不是NFT所有者，无法销毁。当前用户: {}, NFT所有者: {}", currentUserAddress, nftArtwork.getCreatorAddress());
                throw new RuntimeException("当前用户不是NFT所有者，无法销毁");
            }

            // 4. 调用合约burn方法（使用owner地址调用）
            JSONObject contractResult = NftWebaseHttpUrl.burn(
                    ownerAddress,        // 使用owner地址调用
                    currentUserAddress,  // NFT所有者地址（当前登录用户）
                    tokenId              // tokenId
            );

            // 5. 判断合约调用结果
            if (contractResult != null) {
                // 合约调用成功，更新数据库状态
                nftArtwork.setStatus(3); // 3=已销毁
                nftArtworkMapper.updateNftArtwork(nftArtwork);
                log.info("NFT销毁成功，ID: {}", tokenId);
                return true;
            } else {
                log.error("NFT销毁失败，合约调用失败，ID: {}", tokenId);
                return false;
            }
        } catch (Exception e) {
            log.error("销毁NFT艺术品异常", e);
            throw new RuntimeException("销毁NFT艺术品失败: " + e.getMessage(), e);
        }
    }

    /**
     * 上架NFT（更新状态为0）
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean issueNftArtwork(String id) {
        try {
            NftArtwork nftArtwork = nftArtworkMapper.selectNftArtworkById(id);
            if (nftArtwork == null) {
                log.error("NFT艺术品不存在: {}", id);
                return false;
            }
            nftArtwork.setStatus(0); // 0=未上链/上架
            int result = nftArtworkMapper.updateNftArtwork(nftArtwork);
            return result == 1;
        } catch (Exception e) {
            log.error("上架NFT艺术品异常", e);
            throw new RuntimeException("上架NFT艺术品失败: " + e.getMessage(), e);
        }
    }

    /**
     * 获取排行榜（前10名，按 ranking 升序）
     */
    @Override
    public List<NftArtwork> getNftRanking() {
        try {
            return nftArtworkMapper.selectTopNftArtworkByRanking(10);
        } catch (Exception e) {
            log.error("获取排行榜异常", e);
            return java.util.Collections.emptyList();
        }
    }
}
