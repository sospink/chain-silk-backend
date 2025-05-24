package com.fisco.traces.service;

import com.fisco.traces.domain.MachingCheckInfo;
import com.fisco.traces.domain.TraceTransport;

import java.util.List;

public interface MaterialService {
    List<TraceTransport> listCrops(String deptId);

    int changeInToOut(TraceTransport traceTransport);

    int addTransport(TraceTransport traceTransport);

    Boolean createMaching(MachingCheckInfo checkInfo);
}
