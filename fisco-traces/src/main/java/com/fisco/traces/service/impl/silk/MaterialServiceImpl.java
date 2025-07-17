package com.fisco.traces.service.impl.silk;

import com.alibaba.fastjson.JSONObject;
import com.fisco.common.core.domain.entity.SysUser;
import com.fisco.system.mapper.SysUserMapper;
import com.fisco.traces.domain.silk.MachingCheckInfo;
import com.fisco.traces.domain.silk.TraceTransport;
import com.fisco.traces.mapper.silk.MachingCheckInfoMapper;
import com.fisco.traces.mapper.silk.TraceTransportMapper;
import com.fisco.traces.service.handle.silk.MaterialService;
import com.fisco.traces.utils.TraceWebaseHttpUrl;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Log4j2
public class MaterialServiceImpl implements MaterialService {
    @Autowired
    private TraceTransportMapper traceTransportMapper;
    @Autowired
    private MachingCheckInfoMapper machingCheckInfoMapper;

    @Autowired
    private SysUserMapper sysUserMapper;
    @Override
    public List<TraceTransport> listCrops(String deptId) {
        return traceTransportMapper.listCrops(deptId);
    }

    @Override
    public int changeInToOut(TraceTransport traceTransport) {
        return traceTransportMapper.changeInToOut(traceTransport);
    }

    @Override
    public int addTransport(TraceTransport traceTransport) {
        return traceTransportMapper.insertSelective(traceTransport);
    }

    @Override
    public Boolean createMaching(MachingCheckInfo checkInfo) {
        machingCheckInfoMapper.insert(checkInfo);
        return saveMaching2Chain(checkInfo);
    }

    @Override
    public TraceTransport getTraceTransportInfoByTraceIdAndDeptId(String traceId,Integer deptId) {
        return traceTransportMapper.getTraceTransportInfoByTraceId(traceId,deptId);
    }

    private Boolean saveMaching2Chain(MachingCheckInfo checkInfo) {
        List funcParams = new ArrayList<>(); //创建参数列表
        funcParams.add(checkInfo.getId());
        funcParams.add(checkInfo.getCreateTime());
        funcParams.add(checkInfo.getNickName());
        funcParams.add(checkInfo.getPhoneNumber());
        funcParams.add(checkInfo.getDeptName());
        funcParams.add(checkInfo.getCropsId());
        funcParams.add(checkInfo.getTestingResult());
        funcParams.add(checkInfo.getInFactoryTime());
        funcParams.add(checkInfo.getOutFactoryTime());
        funcParams.add(checkInfo.getTestingPhotoUrl());
        funcParams.add(checkInfo.getRemarks());
        SysUser sysUser = sysUserMapper.selectUserByUserName(checkInfo.getName());
        JSONObject res = TraceWebaseHttpUrl.writeContract(sysUser.getChainAccount(), "createMaching", funcParams);
        if (res == null) {
            log.info("createMaching发布失败：发布信息上链失败");
            return false;
        }
        return true;
    }
}
