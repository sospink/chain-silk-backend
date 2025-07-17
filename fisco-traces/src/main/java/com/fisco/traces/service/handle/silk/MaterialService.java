package com.fisco.traces.service.handle.silk;

import com.fisco.traces.domain.silk.MachingCheckInfo;
import com.fisco.traces.domain.silk.TraceTransport;

import java.util.List;

public interface MaterialService {
    List<TraceTransport> listCrops(String deptId);

    int changeInToOut(TraceTransport traceTransport);

    int addTransport(TraceTransport traceTransport);

    Boolean createMaching(MachingCheckInfo checkInfo);

    TraceTransport getTraceTransportInfoByTraceIdAndDeptId(String traceId,Integer deptId);
}
