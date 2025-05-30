package com.fisco.traces.service.impl.silk;

import com.alibaba.fastjson.JSONObject;
import com.fisco.common.core.domain.entity.SysDept;
import com.fisco.common.core.domain.entity.SysUser;
import com.fisco.common.utils.SecurityUtils;
import com.fisco.system.mapper.SysDeptMapper;
import com.fisco.system.mapper.SysUserMapper;
import com.fisco.traces.domain.silk.TraceTransport;
import com.fisco.traces.domain.silk.TraceUserCrops;
import com.fisco.traces.domain.silk.Worm;
import com.fisco.traces.domain.silk.WormGrowth;
import com.fisco.traces.domain.vo.WormGrowthVo;
import com.fisco.traces.domain.vo.WormVo;
import com.fisco.traces.mapper.silk.TraceTransportMapper;
import com.fisco.traces.mapper.silk.TraceUserCropsMapper;
import com.fisco.traces.mapper.silk.WormGrowthMapper;
import com.fisco.traces.mapper.silk.WormMapper;
import com.fisco.traces.service.handle.silk.FarmerService;
import com.fisco.traces.utils.TraceWebaseHttpUrl;
import lombok.extern.log4j.Log4j2;
import org.apache.commons.beanutils.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Log4j2
public class FarmerServiceImpl implements FarmerService {
    @Autowired
    private TraceUserCropsMapper traceCropsMapper;

    @Autowired
    private WormMapper wormMapper;

    @Autowired
    private WormGrowthMapper wormGrowthMapper;

    @Autowired
    private SysUserMapper sysUserMapper;
    @Autowired
    private TraceTransportMapper traceTransportMapper;
    @Autowired
    private SysDeptMapper sysDeptMapper;

    @Override
    public Boolean saveCrops(WormVo wormVo) {
        TraceUserCrops traceCrops=new TraceUserCrops();
        traceCrops.setCropsId(wormVo.getWormId());
        traceCrops.setCropsName(wormVo.getWormName());
        traceCrops.setStatus(wormVo.getStatus());
        traceCrops.setUsername(SecurityUtils.getUsername());
        Worm worm=new Worm();
        try {
            BeanUtils.copyProperties(worm, wormVo);
            wormMapper.insertWorm(worm);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        traceCropsMapper.insert(traceCrops);
        return saveWorm2Chain(wormVo);
    }

    @Override
    public Boolean saveCropsGrow(WormGrowthVo wormGrowthVo){
        WormGrowth wormGrowth=new WormGrowth();
        try {
            BeanUtils.copyProperties(wormGrowth, wormGrowthVo);
            wormGrowthMapper.insertWormGrowth(wormGrowth);
            return saveWormGrow2Chain(wormGrowthVo);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<TraceUserCrops> getCropsByUsername(String username) {
        return traceCropsMapper.getCropsByUsername(username);
    }

    @Override
    public WormVo queryCropsById(String wormId) {
        Worm worm=wormMapper.selectWormById(wormId);
        WormVo wormVo=new WormVo();
        try {
            BeanUtils.copyProperties(wormVo, worm);
            TraceUserCrops traceUserCrops = traceCropsMapper.getCropsByCropsId(wormId);
            String username = traceUserCrops.getUsername();
            SysUser sysUser = sysUserMapper.selectUserByUserName(username);
            wormVo.setUserName(sysUser.getNickName());
            wormVo.setFarmerTel(sysUser.getPhonenumber());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return wormVo;
    }

    @Override
    public List<WormGrowth> queryCropsProcessByCropsId(String wormId){
        List<WormGrowth> wormGrowths = wormGrowthMapper.selectWormGrowthsByWormId(wormId);
        return wormGrowths;
    }

    @Override
    public List<SysUser> getAllDriverByDeptId(String deptId) {
        return sysUserMapper.selectUserByDeptId(deptId);
    }

    @Override
    public int addTransport(TraceTransport traceTransport) {
        int i = traceCropsMapper.updateByCropsId(traceTransport.getCropsId());
        return traceTransportMapper.insertSelective(traceTransport);
    }

    @Override
    public List<SysDept> getFactoryByDeptId(Integer deptId) {
        return sysDeptMapper.getFactoryByDeptId(deptId);
    }


    private Boolean saveWorm2Chain(WormVo wormVo) {
        List funcParams = new ArrayList<>(); //创建参数列表
        funcParams.add(wormVo.getWormId());
        funcParams.add(wormVo.getCreateTime());
        funcParams.add(wormVo.getWormName());
        funcParams.add(wormVo.getWormType());
        funcParams.add(wormVo.getFarmingPlace());
        funcParams.add(wormVo.getFarmerId());
        funcParams.add(wormVo.getFeedType());
        funcParams.add(wormVo.getStartDate());
        funcParams.add(wormVo.getHatchingPeriod());
        funcParams.add(wormVo.getMoltingPeriod());
        funcParams.add(wormVo.getHarvestDate());

        SysUser sysUser = sysUserMapper.selectUserById(Long.valueOf(wormVo.getFarmerId()));
        JSONObject res = TraceWebaseHttpUrl.writeContract(sysUser.getChainAccount(), "createWorm", funcParams);
        if (res == null) {
            log.info("createWorm发布失败：发布信息上链失败");
            return false;
        }
        return true;
    }

    private Boolean saveWormGrow2Chain(WormGrowthVo growthVo) {
        List funcParams = new ArrayList<>(); //创建参数列表
        funcParams.add(growthVo.getWormId());
        funcParams.add(growthVo.getCreateTime());
        funcParams.add(growthVo.getGrowthId());
        funcParams.add(growthVo.getTemperature());
        funcParams.add(growthVo.getHumidness());
        funcParams.add(growthVo.getIllumination());
        funcParams.add(growthVo.getGrowthStage());
        funcParams.add("**************");
        funcParams.add("记录的生长情况");
        SysUser sysUser = sysUserMapper.selectUserById(Long.valueOf(growthVo.getFarmerId()));
        System.out.println(funcParams);
        JSONObject res = TraceWebaseHttpUrl.writeContract(sysUser.getChainAccount(), "recordWormGrowth", funcParams);
        if (res == null) {
            log.info("recordWormGrowth发布失败：发布信息上链失败");
            return false;
        }
        return true;
    }

}
