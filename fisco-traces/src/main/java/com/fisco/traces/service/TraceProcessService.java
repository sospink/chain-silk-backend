package com.fisco.traces.service;

import com.fisco.traces.domain.CusOrderTraceMap;
import com.fisco.traces.domain.TraceOrders;
import com.fisco.traces.domain.customized.*;
import com.fisco.traces.domain.vo.OrderNewVo;
import com.fisco.traces.domain.vo.RawMaterialTraceInfo;
import com.fisco.traces.domain.vo.SupplierProcessVo;
import com.fisco.traces.domain.vo.TraceOrderVo;
import org.omg.CORBA.INTERNAL;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public interface TraceProcessService {
    TraceOrderVo queryChainOrderTraceInfo(String orderId);

    WeavingTraceInfo queryOrderProcessWeavingTraceInfo(String orderId);

    PrintTraceInfo queryOrderProcessPrintTraceInfo(String orderId);

    SeamTraceInfo queryOrderProcessSeamTraceInfo(String orderId);

    PackageTraceInfo queryOrderProcessPackageTraceInfo(String orderId);

    HashMap<String, Object> queryRawMaterialTraceInfo(String orderId);

    ArrayList<Integer> queryAllProcessStatus(String orderId);

    int delivery(String orderId);

    CusOrderTraceMap getTraceIdByOrderId(String orderId);

    HashMap<String,Object> getProcessAllTraceByOrderId(String orderId);

    List<Integer> getOrderCount();

    List<TraceOrders> getOrderListNew();

    List<SupplierProcessVo> queryByKuhnMunkres();

    Integer querySupplierStatus();

}
