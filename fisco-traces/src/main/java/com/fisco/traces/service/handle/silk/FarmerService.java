package com.fisco.traces.service.handle.silk;

import com.fisco.common.core.domain.entity.SysDept;
import com.fisco.common.core.domain.entity.SysUser;
import com.fisco.traces.domain.silk.TraceTransport;
import com.fisco.traces.domain.silk.TraceUserCrops;
import com.fisco.traces.domain.silk.WormGrowth;
import com.fisco.traces.domain.vo.WormGrowthVo;
import com.fisco.traces.domain.vo.WormVo;

import java.util.List;

public interface FarmerService {
    Boolean saveCrops(WormVo wormVo);

    Boolean saveCropsGrow(WormGrowthVo wormGrowthVo);

    List<TraceUserCrops> getCropsByUsername(String username);

    WormVo queryCropsById(String wormId);
    List<WormGrowth> queryCropsProcessByCropsId(String wormId);

    List<SysUser> getAllDriverByDeptId(String deptId);

    int addTransport(TraceTransport traceTransport);

    List<SysDept> getFactoryByDeptId(Integer deptId);
}
