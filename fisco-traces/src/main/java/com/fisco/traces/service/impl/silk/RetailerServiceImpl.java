package com.fisco.traces.service.impl.silk;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.fisco.common.core.domain.entity.SysUser;
import com.fisco.system.mapper.SysUserMapper;
import com.fisco.traces.domain.silk.*;
import com.fisco.traces.mapper.silk.RetailerReceiveMapper;
import com.fisco.traces.mapper.silk.TraceTransportMapper;
import com.fisco.traces.service.handle.silk.RetailerService;
import com.fisco.traces.utils.TraceWebaseHttpUrl;
import com.fisco.traces.utils.TraceDataConverter;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Log4j2
public class RetailerServiceImpl implements RetailerService {
    @Autowired
    private TraceTransportMapper traceTransportMapper;
    @Autowired
    private RetailerReceiveMapper retailerReceiveMapper;
    @Autowired
    private SysUserMapper sysUserMapper;

    @Override
    public int updateReceiveStatus(TraceTransport traceTransport) {
        return traceTransportMapper.updateReceiveStatus(traceTransport);
    }

    @Override
    public Boolean createRetailerReceive(RetailerReceiveInfo retailerReceiveInfo) {

        return saveRetailerReceive2Chain(retailerReceiveInfo);
    }

    @Override
    public RetailerReceiveInfo queryRetailerReceiveByCropsId(String cropsId){
        return retailerReceiveMapper.selectByCropsId(cropsId);
    }

    @Override
    public JSONObject queryBlockTraceByTraceId(String traceId,String userName){
        System.out.println();
        List funcParams = new ArrayList<>(); //创建参数列表
        funcParams.add(traceId);
        SysUser sysUser = sysUserMapper.selectUserByUserName("admin");
        JSONArray res = TraceWebaseHttpUrl.readContract(sysUser.getChainAccount(), "queryAllInfoByTraceId", funcParams);
        System.out.println(res);
        if (res == null) {
            log.info("createRetailer发布失败：发布信息上链失败");

        }
        Worm worm = TraceDataConverter.convertToWorm(res.get(0).toString());
        List<WormGrowth> wormGrowths = TraceDataConverter.convertToWormGrowthList(res.get(1).toString());
        MachingCheckInfo machingCheckInfo = TraceDataConverter.convertToMachingCheckInfo(res.get(2).toString());
        ProductionInfo productionInfo = TraceDataConverter.convertToProductionInfo(res.get(3).toString());
        List<OperationRecord> operationRecords = TraceDataConverter.convertToOperationRecordList(res.get(4).toString());
        RetailerReceiveInfo retailerReceiveInfo = TraceDataConverter.convertToRetailerReceiveInfo(res.get(5).toString());
        RetailerReceiveInfo record = retailerReceiveMapper.selectByCropsId(traceId);
        if (record != null ){
            retailerReceiveInfo.setBlockHash(record.getBlockHash());
            retailerReceiveInfo.setBlockNumber(record.getBlockNumber());
            retailerReceiveInfo.setTransactionHash(record.getTransactionHash());
        }

        JSONObject result=new JSONObject();
        result.put("worm",worm);
        result.put("wormGrowths",wormGrowths);
        result.put("machingCheckInfo",machingCheckInfo);
        result.put("productionInfo",productionInfo);
        result.put("operationRecords",operationRecords);
        result.put("retailerReceiveInfo",retailerReceiveInfo);
        return result;
    }

    private Boolean saveRetailerReceive2Chain(RetailerReceiveInfo retailerReceiveInfo) {
        List funcParams = new ArrayList<>(); //创建参数列表
        funcParams.add(retailerReceiveInfo.getCropsId());
        funcParams.add(retailerReceiveInfo.getCreateTime());
        funcParams.add(retailerReceiveInfo.getCropsId());
        funcParams.add(retailerReceiveInfo.getNickName());
        funcParams.add(retailerReceiveInfo.getName());
        funcParams.add(retailerReceiveInfo.getPhone());
        funcParams.add(retailerReceiveInfo.getDeptName());

        SysUser sysUser = sysUserMapper.selectUserByUserName(retailerReceiveInfo.getName());
        JSONObject res = TraceWebaseHttpUrl.writeContract(sysUser.getChainAccount(), "createRetailer", funcParams);
        if (res == null) {
            log.info("createRetailer发布失败：发布信息上链失败");
            return false;
        }
        String transactionHash = res.get("transactionHash").toString();
        String blockHash = res.get("blockHash").toString();
        String blockNumber = res.get("blockNumber").toString();
        retailerReceiveInfo.setBlockHash(blockHash);
        retailerReceiveInfo.setBlockNumber(Integer.valueOf(blockNumber));
        retailerReceiveInfo.setTransactionHash(transactionHash);
        retailerReceiveMapper.insert(retailerReceiveInfo);
        return true;
    }

}
