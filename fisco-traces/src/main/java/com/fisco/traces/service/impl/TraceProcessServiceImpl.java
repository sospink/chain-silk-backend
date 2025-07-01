package com.fisco.traces.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.fisco.common.core.domain.entity.SysUser;
import com.fisco.common.utils.ServletUtils;
import com.fisco.framework.web.service.TokenService;
import com.fisco.traces.domain.CusOrderTraceMap;
import com.fisco.traces.domain.CusProcessReport;
import com.fisco.traces.domain.CusTrans;
import com.fisco.traces.domain.TraceOrders;
import com.fisco.traces.domain.customized.PackageTraceInfo;
import com.fisco.traces.domain.customized.PrintTraceInfo;
import com.fisco.traces.domain.customized.SeamTraceInfo;
import com.fisco.traces.domain.customized.WeavingTraceInfo;
import com.fisco.traces.domain.vo.RawMaterialTraceInfo;
import com.fisco.traces.domain.vo.TraceOrderVo;
import com.fisco.traces.mapper.CusOrderTraceMapMapper;
import com.fisco.traces.mapper.CusProcessReportMapper;
import com.fisco.traces.mapper.CusTransMapper;
import com.fisco.traces.mapper.TraceOrdersMapper;
import com.fisco.traces.service.TraceProcessService;
import com.fisco.traces.utils.OrderStatus;
import com.fisco.traces.utils.TimeUtils;
import com.fisco.traces.utils.TraceWebaseHttpUrl;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;


@Service
public class TraceProcessServiceImpl implements TraceProcessService {


    @Autowired
    private TokenService  tokenService;

    @Autowired
    private CusTransMapper cusTransMapper;

    @Autowired
    private CusProcessReportMapper cusProcessReportMapper;

    @Autowired
    private TraceOrdersMapper traceOrdersMapper;

    @Autowired
    private CusOrderTraceMapMapper cusOrderTraceMapMapper;



    @Override
    public TraceOrderVo queryChainOrderTraceInfo(String orderId) {
        try {
            SysUser sysUser = getSysUser();
            ArrayList<Object> funcParams = new ArrayList<>();
            funcParams.add(orderId);
            JSONArray res = TraceWebaseHttpUrl.readContract(sysUser.getChainAccount(), "getOrderDetails", funcParams);
            if (res == null) {
                return new TraceOrderVo();
            }
            
            TraceOrders traceOrder = new TraceOrders();
            traceOrder.setOrderId(orderId);
            traceOrder.setColor(res.getString(1));
            traceOrder.setSize(res.get(2).toString());
            traceOrder.setProductName(res.getString(3));
            traceOrder.setMaterial(res.getString(4));
            traceOrder.setCraft(res.getString(5));
            traceOrder.setProductPrice(res.getBigDecimal(7));
            traceOrder.setPattern(res.getString(8));
            traceOrder.setQuantity(res.getInteger(9));

            TraceOrderVo traceOrderVo = new TraceOrderVo();
            BeanUtils.copyProperties(traceOrder,traceOrderVo);
            return traceOrderVo;
        } catch (Exception e) {
            return new TraceOrderVo();
        }
    }

    private SysUser getSysUser() {
        SysUser sysUser = tokenService.getLoginUser(ServletUtils.getRequest()).getUser();
        return sysUser;
    }

    @Override
    public WeavingTraceInfo queryOrderProcessWeavingTraceInfo(String orderId) {
        try {
            // 查询织造溯源信息
            JSONArray res = getObjects(orderId, "getWeavingDetails");
            if (res == null) {
                return new WeavingTraceInfo();
            }
            
            WeavingTraceInfo weavingTraceInfo = new WeavingTraceInfo();
            weavingTraceInfo.setProductId(orderId);
            weavingTraceInfo.setStepName(res.getString(1));
            weavingTraceInfo.setYarnType(res.getString(2));
            weavingTraceInfo.setDescription(res.getString(3));
            weavingTraceInfo.setProducerName(res.getString(4));
            weavingTraceInfo.setStatus(res.getString(5));
            weavingTraceInfo.setWeavingTime(res.getString(6));

            // 查询织造对应的report工序上报数据
            CusProcessReport cusProcessReport = cusProcessReportMapper.selectCusProcessReportByOrderIdAndProcessName(orderId, weavingTraceInfo.getStepName());
            if (cusProcessReport != null) {
                String reportId = cusProcessReport.getId();
                CusTrans cusTransaction = cusTransMapper.selectCusTransById(reportId);
                // 添加工序上报数据和交易信息
                weavingTraceInfo.setCusProcessReport(cusProcessReport);
                weavingTraceInfo.setCusTrans(cusTransaction);
            }
            return weavingTraceInfo;
        } catch (Exception e) {
            return new WeavingTraceInfo();
        }
    }

    @Override
    public PrintTraceInfo queryOrderProcessPrintTraceInfo(String orderId) {
        try {
            JSONArray res = getObjects(orderId, "getPrintDyeingDetails");
            if (res == null) {
                return new PrintTraceInfo();
            }
            
            PrintTraceInfo printTraceInfo = new PrintTraceInfo();
            printTraceInfo.setProductId(orderId);
            printTraceInfo.setStepName(res.getString(1));
            printTraceInfo.setColor(res.getString(2));
            printTraceInfo.setPrintPattern(res.getString(3));
            printTraceInfo.setDescription(res.getString(4));
            printTraceInfo.setProducerName(res.getString(5));
            printTraceInfo.setStatus(res.getString(6));
            printTraceInfo.setPrintDyeingTime(res.getString(7));

            // 查询织造对应的report工序上报数据
            CusProcessReport cusProcessReport = cusProcessReportMapper.selectCusProcessReportByOrderIdAndProcessName(orderId, printTraceInfo.getStepName());
            if (cusProcessReport != null) {
                String reportId = cusProcessReport.getId();
                CusTrans cusTransaction = cusTransMapper.selectCusTransById(reportId);
                // 添加工序上报数据和交易信息
                printTraceInfo.setCusProcessReport(cusProcessReport);
                printTraceInfo.setCusTrans(cusTransaction);
            }
            return printTraceInfo;
        } catch (Exception e) {
            return new PrintTraceInfo();
        }
    }

    @Override
    public SeamTraceInfo queryOrderProcessSeamTraceInfo(String orderId) {
        try {
            JSONArray res = getObjects(orderId, "getSeamDetails");
            System.out.println(res);
            if (res == null) {
                return new SeamTraceInfo();
            }
            SeamTraceInfo seamTraceInfo = new SeamTraceInfo();
            seamTraceInfo.setProductId(orderId);
            seamTraceInfo.setStepName(res.getString(1));
            seamTraceInfo.setSizeSpec(res.getString(2));
            seamTraceInfo.setDescription(res.getString(3));
            seamTraceInfo.setProducerName(res.getString(4));
            seamTraceInfo.setStatus(res.getString(5));
            seamTraceInfo.setSeamTime(res.getString(6));
            // 查询织造对应的report工序上报数据
            CusProcessReport cusProcessReport = cusProcessReportMapper.selectCusProcessReportByOrderIdAndProcessName(orderId, seamTraceInfo.getStepName());
            System.out.println(cusProcessReport);
            if (cusProcessReport != null) {
                String reportId = cusProcessReport.getId();
                CusTrans cusTransaction = cusTransMapper.selectCusTransById(reportId);
                // 添加工序上报数据和交易信息
                seamTraceInfo.setCusProcessReport(cusProcessReport);
                seamTraceInfo.setCusTrans(cusTransaction);
            }
            System.out.println(seamTraceInfo);
            return seamTraceInfo;
        } catch (Exception e) {
            return new SeamTraceInfo();
        }
    }

    @Override
    public PackageTraceInfo queryOrderProcessPackageTraceInfo(String orderId) {
        try {
            JSONArray res = getObjects(orderId, "getPackagDetails");
            if (res == null) {
                return new PackageTraceInfo();
            }
            
            PackageTraceInfo packageTraceInfo = new PackageTraceInfo();
            packageTraceInfo.setProductId(orderId);
            packageTraceInfo.setStepName(res.getString(1));
            packageTraceInfo.setPackageMaterial(res.getString(2));
            packageTraceInfo.setLogisticsCode(res.getString(3));
            packageTraceInfo.setDescription(res.getString(4));
            packageTraceInfo.setProducerName(res.getString(5));
            packageTraceInfo.setStatus(res.getString(6));
            packageTraceInfo.setPackagTime(res.getString(7));

            // 查询织造对应的report工序上报数据
            CusProcessReport cusProcessReport = cusProcessReportMapper.selectCusProcessReportByOrderIdAndProcessName(orderId, packageTraceInfo.getStepName());
            if (cusProcessReport != null) {
                String reportId = cusProcessReport.getId();
                CusTrans cusTransaction = cusTransMapper.selectCusTransById(reportId);
                // 添加工序上报数据和交易信息
                packageTraceInfo.setCusProcessReport(cusProcessReport);
                packageTraceInfo.setCusTrans(cusTransaction);
            }
            return packageTraceInfo;
        } catch (Exception e) {
            return new PackageTraceInfo();
        }
    }

    @Override
    public HashMap<String, Object> queryRawMaterialTraceInfo(String orderId) {
        try {
            JSONArray res = getObjects(orderId, "getRawMaterialDetails");
            if (res == null) {
                return new HashMap<>();
            }
            RawMaterialTraceInfo rawMaterialTraceInfo = new RawMaterialTraceInfo();
            rawMaterialTraceInfo.setProductId(orderId);
            rawMaterialTraceInfo.setStepName(res.getString(1));
            rawMaterialTraceInfo.setBatchNumber(res.getString(2));
            rawMaterialTraceInfo.setMaterialType(res.getString(3));
            rawMaterialTraceInfo.setMaterialSource(res.getString(4));
            rawMaterialTraceInfo.setQuality(res.getString(5));
            rawMaterialTraceInfo.setResult(res.getString(6));
            rawMaterialTraceInfo.setStatus(res.getString(7));
            rawMaterialTraceInfo.setPurchaseTime(res.getString(8));

            CusTrans cusTran = null;
            if (rawMaterialTraceInfo.getBatchNumber() != null) {
                cusTran = cusTransMapper.selectCusTransById(rawMaterialTraceInfo.getBatchNumber());
            }

            System.out.println(rawMaterialTraceInfo);
            HashMap<String, Object> hashMap = new HashMap<>();
            hashMap.put("RawMaterialTraceInfo", rawMaterialTraceInfo);
            hashMap.put("CusTran", cusTran);
            return hashMap;
        } catch (Exception e) {
            return new HashMap<>();
        }
    }

    private JSONArray getObjects(String orderId, String funcName) {
        try {
            SysUser sysUser = getSysUser();
            ArrayList<Object> funcParams = new ArrayList<>();
            funcParams.add(orderId);
            JSONArray res = TraceWebaseHttpUrl.readContract(sysUser.getChainAccount(), funcName, funcParams);
            return res;
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public ArrayList<Integer> queryAllProcessStatus(String orderId) {
        try {
            JSONArray rawMaterialDetails = getObjects(orderId, "getRawMaterialDetails");
            JSONArray weavingDetails = getObjects(orderId, "getWeavingDetails");
            JSONArray printDyeingDetails = getObjects(orderId, "getPrintDyeingDetails");
            JSONArray seamDetails = getObjects(orderId, "getSeamDetails");
            JSONArray packagDetails = getObjects(orderId, "getPackagDetails");

            // 检查是否有任何一个查询结果为空
            if (rawMaterialDetails == null || weavingDetails == null || 
                printDyeingDetails == null || seamDetails == null || packagDetails == null) {
                return new ArrayList<>();
            }

            ArrayList<String> status = new ArrayList<>();
            status.add(rawMaterialDetails.getString(7));
            status.add(weavingDetails.getString(5));
            status.add(printDyeingDetails.getString(6));
            status.add(seamDetails.getString(5));
            status.add(packagDetails.getString(6));

            ArrayList<Integer> processStatus = new ArrayList<>();
            status.forEach(s -> {
                if (s.equals("已完成")) {
                    processStatus.add(2);
                } else {
                    processStatus.add(1);
                }
            });

            return processStatus;
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    @Override
    public int delivery(String orderId) {
        // 查询溯源订单信息
        TraceOrders traceOrders = traceOrdersMapper.selectTraceOrdersById(orderId);
        traceOrders.setStatus(OrderStatus.SHIPPED.STATUS);
        return traceOrdersMapper.updateTraceOrders(traceOrders);
    }

    @Override
    public CusOrderTraceMap getTraceIdByOrderId(String orderId) {
        return cusOrderTraceMapMapper.selectCusOrderTraceMapByOrderId(orderId);
    }
}
