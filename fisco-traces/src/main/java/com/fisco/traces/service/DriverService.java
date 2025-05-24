package com.fisco.traces.service;

import com.fisco.traces.domain.TraceTransport;
import com.fisco.traces.domain.vo.TransportInfoVo;

import java.util.List;

public interface DriverService {
    List<TraceTransport> listTransport(String driverId);

    Boolean saveAndUpdateTransportInfoToDb(TransportInfoVo transportInfoVo);
}
