package com.fisco.traces.controller.nft;

import com.fisco.common.core.controller.BaseController;
import com.fisco.common.core.domain.AjaxResult;
import com.fisco.common.utils.ServletUtils;
import com.fisco.framework.web.service.TokenService;
import com.fisco.traces.domain.dto.nft.NftArtworkCreateReq;
import com.fisco.traces.domain.dto.nft.NftTransferReq;
import com.fisco.traces.domain.nft.NftArtwork;
import com.fisco.traces.service.handle.nft.NftArtworkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * NFT艺术品Controller
 */
@RestController
@RequestMapping("/nft/artwork")
public class NftArtworkController extends BaseController {

    @Autowired
    private NftArtworkService nftArtworkService;

    @Autowired
    private TokenService tokenService;

    /**
     * 创建NFT艺术品
     * POST /nft/artwork/create
     */
    @PostMapping("/create")
    public AjaxResult create(@RequestBody NftArtworkCreateReq createReq) {
        try {
            // 参数校验
            if (createReq.getName() == null || createReq.getName().trim().isEmpty()) {
                return AjaxResult.error("NFT名称不能为空");
            }
            if (createReq.getSeries() == null || createReq.getSeries().trim().isEmpty()) {
                return AjaxResult.error("NFT系列不能为空");
            }
            // 注意：creatorAddress 已改为从当前登录用户获取，不再需要从请求参数传入
            if (createReq.getPrice() == null) {
                return AjaxResult.error("NFT价格不能为空");
            }
            if (createReq.getTotalStock() == null || createReq.getTotalStock() <= 0) {
                return AjaxResult.error("总库存量必须大于0");
            }

            Boolean result = nftArtworkService.createNftArtwork(createReq);
            if (result) {
                return AjaxResult.success("NFT艺术品创建成功");
            } else {
                return AjaxResult.error("NFT艺术品创建失败，请检查合约调用");
            }
        } catch (Exception e) {
            return AjaxResult.error("创建失败: " + e.getMessage());
        }
    }

    /**
     * 根据ID查询NFT艺术品
     * GET /nft/artwork/{id}
     */
    @GetMapping("/{id}")
    public AjaxResult getById(@PathVariable String id) {
        try {
            NftArtwork nftArtwork = nftArtworkService.getNftArtworkById(id);
            if (nftArtwork == null) {
                return AjaxResult.error("NFT艺术品不存在");
            }
            return AjaxResult.success("查询成功", nftArtwork);
        } catch (Exception e) {
            return AjaxResult.error("查询失败: " + e.getMessage());
        }
    }

    /**
     * 根据系列查询NFT艺术品列表
     * GET /nft/artwork/series/{series}
     */
    @GetMapping("/series/{series}")
    public AjaxResult getBySeries(@PathVariable String series) {
        try {
            List<NftArtwork> list = nftArtworkService.getNftArtworkBySeries(series);
            return AjaxResult.success("查询成功", list);
        } catch (Exception e) {
            return AjaxResult.error("查询失败: " + e.getMessage());
        }
    }

    /**
     * 根据创作者地址查询NFT艺术品列表
     * GET /nft/artwork/creator/{address}
     */
    @GetMapping("/creator/{address}")
    public AjaxResult getByCreatorAddress(@PathVariable String address) {
        try {
            List<NftArtwork> list = nftArtworkService.getNftArtworkByCreatorAddress(address);
            return AjaxResult.success("查询成功", list);
        } catch (Exception e) {
            return AjaxResult.error("查询失败: " + e.getMessage());
        }
    }

    /**
     * 查询当前登录用户的NFT艺术品列表
     * GET /nft/artwork/my
     */
    @GetMapping("/my")
    public AjaxResult getMyNftArtworks() {
        try {
            // 从当前登录用户获取地址
            String currentUserAddress = tokenService.getLoginUser(ServletUtils.getRequest()).getUser().getChainAddress();
            if (currentUserAddress == null || currentUserAddress.trim().isEmpty()) {
                currentUserAddress = tokenService.getLoginUser(ServletUtils.getRequest()).getUser().getChainAccount();
            }
            if (currentUserAddress == null || currentUserAddress.trim().isEmpty()) {
                return AjaxResult.error("当前用户未绑定区块链地址");
            }
            List<NftArtwork> list = nftArtworkService.getNftArtworkByCreatorAddress(currentUserAddress);
            return AjaxResult.success("查询成功", list);
        } catch (Exception e) {
            return AjaxResult.error("查询失败: " + e.getMessage());
        }
    }

    /**
     * 分页查询所有NFT艺术品
     * GET /nft/artwork/list?pageNum=1&pageSize=10
     */
    @GetMapping("/list")
    public AjaxResult getAll(@RequestParam(defaultValue = "1") int pageNum,
                             @RequestParam(defaultValue = "10") int pageSize) {
        try {
            List<NftArtwork> list = nftArtworkService.getAllNftArtworks(pageNum, pageSize);
            return AjaxResult.success("查询成功", list);
        } catch (Exception e) {
            return AjaxResult.error("查询失败: " + e.getMessage());
        }
    }

    /**
     * 根据状态查询NFT艺术品列表
     * GET /nft/artwork/status/{status}
     */
    @GetMapping("/status/{status}")
    public AjaxResult getByStatus(@PathVariable Integer status) {
        try {
            List<NftArtwork> list = nftArtworkService.getNftArtworkByStatus(status);
            return AjaxResult.success("查询成功", list);
        } catch (Exception e) {
            return AjaxResult.error("查询失败: " + e.getMessage());
        }
    }

    /**
     * 转移NFT艺术品
     * POST /nft/artwork/transfer
     */
    @PostMapping("/transfer")
    public AjaxResult transfer(@RequestBody NftTransferReq transferReq) {
        try {
            // 参数校验
            if (transferReq.getTokenId() == null || transferReq.getTokenId().trim().isEmpty()) {
                return AjaxResult.error("NFT ID不能为空");
            }
            if (transferReq.getToAddress() == null || transferReq.getToAddress().trim().isEmpty()) {
                return AjaxResult.error("接收者地址不能为空");
            }

            Boolean result = nftArtworkService.transferNftArtwork(transferReq);
            if (result) {
                return AjaxResult.success("NFT转移成功");
            } else {
                return AjaxResult.error("NFT转移失败，请检查合约调用");
            }
        } catch (Exception e) {
            return AjaxResult.error("转移失败: " + e.getMessage());
        }
    }

    /**
     * 销毁NFT艺术品
     * POST /nft/artwork/burn/{tokenId}
     */
    @PostMapping("/burn/{tokenId}")
    public AjaxResult burn(@PathVariable String tokenId) {
        try {
            if (tokenId == null || tokenId.trim().isEmpty()) {
                return AjaxResult.error("NFT ID不能为空");
            }

            Boolean result = nftArtworkService.burnNftArtwork(tokenId);
            if (result) {
                return AjaxResult.success("NFT销毁成功");
            } else {
                return AjaxResult.error("NFT销毁失败，请检查合约调用");
            }
        } catch (Exception e) {
            return AjaxResult.error("销毁失败: " + e.getMessage());
        }
    }

    /**
     * 上架NFT艺术品
     * POST /nft/artwork/issue/{id}
     */
    @PostMapping("/issue/{id}")
    public AjaxResult issue(@PathVariable String id) {
        try {
            Boolean result = nftArtworkService.issueNftArtwork(id);
            if (result) {
                return AjaxResult.success("NFT上架成功");
            } else {
                return AjaxResult.error("NFT上架失败");
            }
        } catch (Exception e) {
            return AjaxResult.error("上架失败: " + e.getMessage());
        }
    }

    /**
     * 获取排行榜（前10名）
     * GET /nft/artwork/ranking
     */
    @GetMapping("/ranking")
    public AjaxResult getRanking() {
        try {
            List<NftArtwork> list = nftArtworkService.getNftRanking();
            return AjaxResult.success("查询成功", list);
        } catch (Exception e) {
            return AjaxResult.error("查询失败: " + e.getMessage());
        }
    }
}
