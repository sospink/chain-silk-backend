package com.fisco.traces.service.handle.silk;

import com.fisco.traces.domain.silk.TraceTransport;
import com.fisco.traces.domain.vo.TransportInfoVo;

import java.util.List;

public interface DriverService {
    List<TraceTransport> listTransport(String driverId);

    Boolean saveAndUpdateTransportInfoToDb(TransportInfoVo transportInfoVo);
}
