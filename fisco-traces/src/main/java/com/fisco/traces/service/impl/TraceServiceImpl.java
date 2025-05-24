package com.fisco.traces.service.impl;

import com.fisco.traces.domain.OperationRecord;
import com.fisco.traces.domain.ProductionInfo;
import com.fisco.traces.domain.RetailerReceiveInfo;
import com.fisco.traces.domain.WormGrowth;
import com.fisco.traces.domain.vo.WormVo;
import com.fisco.traces.service.FarmerService;
import com.fisco.traces.service.ProductService;
import com.fisco.traces.service.RetailerService;
import com.fisco.traces.service.TraceService;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.HashMap;
import java.util.List;

public class TraceServiceImpl implements TraceService {
    @Autowired
    private FarmerService farmerService;

    @Autowired
    private ProductService productService;

    @Autowired
    private RetailerService retailerService;
    @Override
    public void queryTraceInfoByTraceId(String cropsId) {
//        RetailerReceiveInfo retailerReceiveInfo = retailerService.queryRetailerReceiveByCropsId(traceId);
//        String cropsId = retailerReceiveInfo.getCropsId();
        WormVo wormVo = farmerService.queryCropsById(cropsId);
        List<WormGrowth> wormGrowths = farmerService.queryCropsProcessByCropsId(cropsId);
        ProductionInfo productionInfo = productService.queryProductInfoByCropsId(cropsId);
        List<OperationRecord> operationRecords = productService.queryOperationByCropsId(cropsId);
        HashMap<Object, Object> map = new HashMap<>();
        System.out.println(wormVo);
        System.out.println(wormGrowths);
        System.out.println(productionInfo);
        System.out.println(operationRecords);

    }
}
