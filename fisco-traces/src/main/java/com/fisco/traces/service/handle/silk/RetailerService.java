package com.fisco.traces.service.handle.silk;

import com.alibaba.fastjson.JSONObject;
import com.fisco.traces.domain.silk.RetailerReceiveInfo;
import com.fisco.traces.domain.silk.TraceTransport;

public interface RetailerService {
    int updateReceiveStatus(TraceTransport traceTransport);

    Boolean createRetailerReceive(RetailerReceiveInfo retailerReceiveInfo);

    RetailerReceiveInfo queryRetailerReceiveByCropsId(String cropsId);

    JSONObject queryBlockTraceByTraceId(String traceId, String userName);
}
