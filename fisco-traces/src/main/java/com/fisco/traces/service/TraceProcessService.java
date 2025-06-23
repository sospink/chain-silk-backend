package com.fisco.traces.service;

import com.fisco.traces.domain.TraceOrders;
import com.fisco.traces.domain.customized.*;
import com.fisco.traces.domain.vo.RawMaterialTraceInfo;
import com.fisco.traces.domain.vo.TraceOrderVo;

public interface TraceProcessService {
    TraceOrderVo queryChainOrderTraceInfo(String orderId);

    WeavingTraceInfo queryOrderProcessWeavingTraceInfo(String orderId);

    PrintTraceInfo queryOrderProcessPrintTraceInfo(String orderId);

    SeamTraceInfo queryOrderProcessSeamTraceInfo(String orderId);

    PackageTraceInfo queryOrderProcessPackageTraceInfo(String orderId);

    RawMaterialTraceInfo queryRawMaterialTraceInfo(String orderId);
}
