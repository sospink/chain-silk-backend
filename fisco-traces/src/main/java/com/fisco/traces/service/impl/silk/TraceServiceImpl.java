package com.fisco.traces.service.impl.silk;

import com.fisco.traces.domain.silk.OperationRecord;
import com.fisco.traces.domain.silk.ProductionInfo;
import com.fisco.traces.domain.silk.WormGrowth;
import com.fisco.traces.domain.vo.WormVo;
import com.fisco.traces.service.handle.silk.FarmerService;
import com.fisco.traces.service.handle.silk.ProductService;
import com.fisco.traces.service.handle.silk.RetailerService;
import com.fisco.traces.service.handle.silk.TraceService;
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
