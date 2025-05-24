package com.fisco.traces.service;

import com.alibaba.fastjson.JSONObject;
import com.fisco.traces.domain.RetailerReceiveInfo;
import com.fisco.traces.domain.TraceTransport;

public interface RetailerService {
    int updateReceiveStatus(TraceTransport traceTransport);

    Boolean createRetailerReceive(RetailerReceiveInfo retailerReceiveInfo);

    RetailerReceiveInfo queryRetailerReceiveByCropsId(String cropsId);

    JSONObject queryBlockTraceByTraceId(String traceId, String userName);
}
