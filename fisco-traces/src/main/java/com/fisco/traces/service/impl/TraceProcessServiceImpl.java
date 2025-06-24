package com.fisco.traces.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.fisco.common.core.domain.entity.SysUser;
import com.fisco.common.utils.ServletUtils;
import com.fisco.framework.web.service.TokenService;
import com.fisco.traces.domain.CusTrans;
import com.fisco.traces.domain.TraceOrders;
import com.fisco.traces.domain.customized.PackageTraceInfo;
import com.fisco.traces.domain.customized.PrintTraceInfo;
import com.fisco.traces.domain.customized.SeamTraceInfo;
import com.fisco.traces.domain.customized.WeavingTraceInfo;
import com.fisco.traces.domain.vo.RawMaterialTraceInfo;
import com.fisco.traces.domain.vo.TraceOrderVo;
import com.fisco.traces.mapper.CusTransMapper;
import com.fisco.traces.service.TraceProcessService;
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


    @Override
    public TraceOrderVo queryChainOrderTraceInfo(String orderId) {
        SysUser sysUser = getSysUser();
        ArrayList<Object> funcParams = new ArrayList<>();
        funcParams.add(orderId);
        JSONArray res = TraceWebaseHttpUrl.readContract(sysUser.getChainAccount(), "getOrderDetails", funcParams);
        TraceOrders traceOrder = new TraceOrders();
        traceOrder.setOrderId(orderId);
        traceOrder.setColor(res.getString(1));
        traceOrder.setSize(res.get(2).toString().split(" ")[0] + "CM" + "x" + res.get(2).toString().split(" ")[1] + "CM");
        traceOrder.setProductName(res.getString(3));
        traceOrder.setMaterial(res.getString(4));
        traceOrder.setCraft(res.getString(5));
        traceOrder.setProductPrice(res.getBigDecimal(7));
        traceOrder.setPattern(res.getString(8));
        traceOrder.setQuantity(res.getLong(9));

        TraceOrderVo traceOrderVo = new TraceOrderVo();
        BeanUtils.copyProperties(traceOrder,traceOrderVo);
        return traceOrderVo;
    }

    private SysUser getSysUser() {
        SysUser sysUser = tokenService.getLoginUser(ServletUtils.getRequest()).getUser();
        return sysUser;
    }

    @Override
    public WeavingTraceInfo queryOrderProcessWeavingTraceInfo(String orderId) {
        SysUser sysUser = getSysUser();
        ArrayList<Object> funcParams = new ArrayList<>();
        funcParams.add(orderId);
        JSONArray res = TraceWebaseHttpUrl.readContract(sysUser.getChainAccount(), "getWeavingDetails", funcParams);
        WeavingTraceInfo weavingTraceInfo = new WeavingTraceInfo();
        weavingTraceInfo.setProductId(orderId);
        weavingTraceInfo.setStepName(res.getString(1));
        weavingTraceInfo.setYarnType(res.getString(2));
        weavingTraceInfo.setDescription(res.getString(3));
        weavingTraceInfo.setProducerName(res.getString(4));
        weavingTraceInfo.setStatus(res.getString(5));
        weavingTraceInfo.setWeavingTime(res.getString(6));
        return weavingTraceInfo;
    }

    @Override
    public PrintTraceInfo queryOrderProcessPrintTraceInfo(String orderId) {
        SysUser sysUser = getSysUser();
        ArrayList<Object> funcParams = new ArrayList<>();
        funcParams.add(orderId);
        JSONArray res = TraceWebaseHttpUrl.readContract(sysUser.getChainAccount(), "getPrintDyeingDetails", funcParams);
        PrintTraceInfo printTraceInfo = new PrintTraceInfo();
        printTraceInfo.setProductId(orderId);
        printTraceInfo.setStepName(res.getString(1));
        printTraceInfo.setColor(res.getString(2));
        printTraceInfo.setPrintPattern(res.getString(3));
        printTraceInfo.setDescription(res.getString(4));
        printTraceInfo.setProducerName(res.getString(5));
        printTraceInfo.setStatus(res.getString(6));
        printTraceInfo.setPrintDyeingTime(res.getString(7));
        return printTraceInfo;
    }

    @Override
    public SeamTraceInfo queryOrderProcessSeamTraceInfo(String orderId) {
        SysUser sysUser = getSysUser();
        ArrayList<Object> funcParams = new ArrayList<>();
        funcParams.add(orderId);
        JSONArray res = TraceWebaseHttpUrl.readContract(sysUser.getChainAccount(), "getSeamDetails", funcParams);
        SeamTraceInfo seamTraceInfo = new SeamTraceInfo();
        seamTraceInfo.setProductId(orderId);
        seamTraceInfo.setStepName(res.getString(1));
        seamTraceInfo.setSizeSpec(res.getString(2).split(" ")[0] + "CM" + "x" + res.getString(2).split(" ")[1] + "CM");
        seamTraceInfo.setDescription(res.getString(3));
        seamTraceInfo.setProducerName(res.getString(4));
        seamTraceInfo.setStatus(res.getString(5));
        seamTraceInfo.setSeamTime(res.getString(6));

        return seamTraceInfo;
    }

    @Override
    public PackageTraceInfo queryOrderProcessPackageTraceInfo(String orderId) {
        SysUser sysUser = getSysUser();
        ArrayList<Object> funcParams = new ArrayList<>();
        funcParams.add(orderId);
        JSONArray res = TraceWebaseHttpUrl.readContract(sysUser.getChainAccount(), "getPackagDetails", funcParams);

        PackageTraceInfo packageTraceInfo = new PackageTraceInfo();
        packageTraceInfo.setProductId(orderId);
        packageTraceInfo.setStepName(res.getString(1));
        packageTraceInfo.setPackageMaterial(res.getString(2));
        packageTraceInfo.setLogisticsCode(res.getString(3));
        packageTraceInfo.setDescription(res.getString(4));
        packageTraceInfo.setProducerName(res.getString(5));
        packageTraceInfo.setStatus(res.getString(6));
        packageTraceInfo.setPackagTime(res.getString(7));
        return packageTraceInfo;
    }

    @Override
    public HashMap<String, Object> queryRawMaterialTraceInfo(String orderId) {
        JSONArray res = getObjects(orderId,"getRawMaterialDetails");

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

        CusTrans cusTran =  cusTransMapper.selectCusTransById(rawMaterialTraceInfo.getBatchNumber());
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("RawMaterialTraceInfo",rawMaterialTraceInfo);
        hashMap.put("CusTran",cusTran);
        return hashMap;
    }

    private JSONArray getObjects(String orderId,String funcName) {
        SysUser sysUser = getSysUser();
        ArrayList<Object> funcParams = new ArrayList<>();
        funcParams.add(orderId);
        JSONArray res = TraceWebaseHttpUrl.readContract(sysUser.getChainAccount(), funcName, funcParams);
        return res;
    }

    @Override
    public ArrayList<Integer> queryAllProcessStatus(String orderId) {
        JSONArray rawMaterialDetails = getObjects(orderId, "getRawMaterialDetails");
        JSONArray weavingDetails = getObjects(orderId, "getWeavingDetails");
        JSONArray printDyeingDetails = getObjects(orderId, "getPrintDyeingDetails");
        JSONArray seamDetails = getObjects(orderId, "getSeamDetails");
        JSONArray packagDetails = getObjects(orderId, "getPackagDetails");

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
            }else {
                processStatus.add(1);
            }
        });

        return processStatus;
    }
}
