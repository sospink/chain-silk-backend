package com.fisco.traces.service.impl.silk;

import com.alibaba.fastjson.JSONObject;
import com.fisco.common.core.domain.entity.SysUser;
import com.fisco.system.mapper.SysUserMapper;
import com.fisco.traces.domain.silk.TraceLngLat;
import com.fisco.traces.domain.silk.TraceTransport;
import com.fisco.traces.domain.silk.TransportInfo;
import com.fisco.traces.domain.vo.TransportInfoVo;
import com.fisco.traces.mapper.silk.TraceLngLatMapper;
import com.fisco.traces.mapper.silk.TraceTransportMapper;
import com.fisco.traces.mapper.silk.TransportInfoMapper;
import com.fisco.traces.service.handle.silk.DriverService;
import com.fisco.traces.utils.TraceWebaseHttpUrl;
import lombok.extern.log4j.Log4j2;
import org.apache.commons.beanutils.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Log4j2
public class DriverServiceImpl implements DriverService {
    @Autowired
    private TraceTransportMapper traceTransportMapper;

    @Autowired
    private TransportInfoMapper transportInfoMapper;

    @Autowired
    private SysUserMapper sysUserMapper;
    @Autowired
    private TraceLngLatMapper traceLngLatMapper;
    @Override
    public List<TraceTransport> listTransport(String driverId) {
        return traceTransportMapper.listTransport(driverId);
    }

    @Override
    public Boolean saveAndUpdateTransportInfoToDb(TransportInfoVo transportInfoVo) {
        TransportInfo transportInfo=new TransportInfo();
        try {
            BeanUtils.copyProperties(transportInfo, transportInfoVo);
            transportInfo.setId(transportInfoVo.getDriverId());
            transportInfoMapper.insert(transportInfo);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        TraceLngLat traceLngLat=new TraceLngLat();
        traceLngLat.setLat(transportInfoVo.getLat());
        traceLngLat.setLng(transportInfoVo.getLng());
        traceLngLat.setId(transportInfoVo.getId());
        traceLngLat.setStatus(transportInfoVo.getStatus());
        traceLngLat.setCropsId(transportInfoVo.getCropsId());
        traceLngLat.setOutFactoryStatus(transportInfoVo.getOutFactoryStatus());
        traceLngLatMapper.insertSelective(traceLngLat);

        TraceTransport traceTransport = new TraceTransport();
        traceTransport.setOutFactoryStatus(transportInfoVo.getOutFactoryStatus());
        traceTransport.setId(transportInfoVo.getId());
        traceTransport.setCropsId(transportInfoVo.getCropsId());
        traceTransport.setStatus(transportInfoVo.getStatus());
        traceTransportMapper.updateByCropsId(traceTransport);

        return saveTransport2Chain(transportInfoVo);
    }

    private Boolean saveTransport2Chain(TransportInfoVo transportInfoVo) {
        List funcParams = new ArrayList<>(); //创建参数列表
        funcParams.add(transportInfoVo.getDriverId());
        funcParams.add(transportInfoVo.getName());
        funcParams.add(transportInfoVo.getNickName());
        funcParams.add(transportInfoVo.getPhoneNumber());
        funcParams.add(transportInfoVo.getDeptName());
        funcParams.add(transportInfoVo.getTransportDate());
        funcParams.add(transportInfoVo.getTipInfo());
        funcParams.add(transportInfoVo.getCropsId());
        funcParams.add(transportInfoVo.getTag());
        SysUser sysUser = sysUserMapper.selectUserByUserName(transportInfoVo.getName());
        JSONObject res = TraceWebaseHttpUrl.writeContract(sysUser.getChainAccount(), "createTransport", funcParams);
        if (res == null) {
            log.info("createTransport发布失败：发布信息上链失败");
            return false;
        }
        return true;
    }

}
