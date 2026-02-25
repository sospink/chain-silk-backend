package com.fisco.traces.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.fisco.common.core.domain.entity.SysUser;
import com.fisco.common.utils.ServletUtils;
import com.fisco.framework.web.service.TokenService;
import com.fisco.traces.domain.*;
import com.fisco.traces.domain.customized.PackageTraceInfo;
import com.fisco.traces.domain.customized.PrintTraceInfo;
import com.fisco.traces.domain.customized.SeamTraceInfo;
import com.fisco.traces.domain.customized.WeavingTraceInfo;
import com.fisco.traces.domain.vo.OrderNewVo;
import com.fisco.traces.domain.vo.RawMaterialTraceInfo;
import com.fisco.traces.domain.vo.SupplierProcessVo;
import com.fisco.traces.domain.vo.TraceOrderVo;
import com.fisco.traces.mapper.*;
import com.fisco.traces.mapper.customized.OrderProcessMapper;
import com.fisco.traces.service.TraceProcessService;
import com.fisco.traces.utils.OrderStatus;
import com.fisco.traces.utils.TimeUtils;
import com.fisco.traces.utils.TraceWebaseHttpUrl;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tk.mybatis.mapper.annotation.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Arrays;


@Service
public class TraceProcessServiceImpl implements TraceProcessService {

    private static final Logger log = LoggerFactory.getLogger(TraceProcessServiceImpl.class);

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


    @Autowired
    private OrderProcessMapper orderProcessMapper;


    @Autowired
    private SupplierProcessMapper supplierProcessMapper;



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

    @Override
    public HashMap<String, Object> getProcessAllTraceByOrderId(String traceId) {

        CusOrderTraceMap cusOrderTraceMap = cusOrderTraceMapMapper.selectCusOrderTraceMapByTraceId(traceId);
        
        // 检查查询结果是否为null
        if (cusOrderTraceMap == null) {
            log.warn("未找到溯源码对应的订单映射信息, traceId: {}", traceId);
            throw new RuntimeException("未找到该溯源码对应的订单信息");
        }
        
        String orderId = cusOrderTraceMap.getOrderId();
        
        // 检查orderId是否为null或空
        if (orderId == null || orderId.trim().isEmpty()) {
            log.warn("订单ID为空, traceId: {}", traceId);
            throw new RuntimeException("订单ID为空，无法查询工序溯源信息");
        }

        // 工序对应的溯源信息
        WeavingTraceInfo weavingTraceInfo = this.queryOrderProcessWeavingTraceInfo(orderId);
        PrintTraceInfo printTraceInfo = this.queryOrderProcessPrintTraceInfo(orderId);
        SeamTraceInfo seamTraceInfo = this.queryOrderProcessSeamTraceInfo(orderId);
        PackageTraceInfo packageTraceInfo = this.queryOrderProcessPackageTraceInfo(orderId);
        HashMap<String, Object> hashMap = this.queryRawMaterialTraceInfo(orderId);
        RawMaterialTraceInfo rawMaterialTraceInfo = (RawMaterialTraceInfo) hashMap.get("RawMaterialTraceInfo");
        CusTrans cusTrans = (CusTrans) hashMap.get("CusTran");
        rawMaterialTraceInfo.setCusTrans(cusTrans);

        HashMap<String, Object> traceMap = new HashMap<>();
        traceMap.put("weavingData",weavingTraceInfo);
        traceMap.put("printData",printTraceInfo);
        traceMap.put("seamData",seamTraceInfo);
        traceMap.put("packageData",packageTraceInfo);
        traceMap.put("rawMaterialData",rawMaterialTraceInfo);

        return traceMap;
    }

    @Override
    public List<Integer> getOrderCount() {
        // 查询订单总数
        Integer orderTotal = traceOrdersMapper.selectOrderTotal();
        // 查询已完成的订单
        Integer orderOverTotal =  traceOrdersMapper.selectOrderOverTotal();
        // 查询运行中的订单
        Integer orderNotOverTotal = traceOrdersMapper.selectOrderNotOverTotal();

        ArrayList<Integer> total = new ArrayList<>();
        total.add(orderTotal);
        total.add(orderOverTotal);
        total.add(orderNotOverTotal);

        return total;
    }

    @Override
    public List<TraceOrders> getOrderListNew() {
        return traceOrdersMapper.selectTraceOrdersListNew();
    }

    @Override
    public List<SupplierProcessVo> queryByKuhnMunkres() {
        // 获取所有供应商信息
        List<SupplierProcessVo> supplierProcessVos = orderProcessMapper.selectOptimalSuppliers();
        
        if (supplierProcessVos == null || supplierProcessVos.isEmpty()) {
            log.info("没有找到供应商信息");
            return Collections.emptyList();
        }
        
        log.info("获取到 {} 个供应商信息", supplierProcessVos.size());
        
        // 按工序分组供应商
        Map<String, List<SupplierProcessVo>> processSuppliersMap = new HashMap<>();
        for (SupplierProcessVo supplier : supplierProcessVos) {
            // 处理多个工序的情况，如"织造,印染"
            String[] processes = supplier.getProcess().split(",");
            for (String process : processes) {
                if (!processSuppliersMap.containsKey(process)) {
                    processSuppliersMap.put(process, new ArrayList<>());
                }
                processSuppliersMap.get(process).add(supplier);
            }
        }
        
        // 获取所有工序名称
        List<String> processNames = new ArrayList<>(processSuppliersMap.keySet());
        log.info("识别到的工序: {}", processNames);
        
        // 为每个工序选择最优供应商
        List<SupplierProcessVo> optimalSuppliers = new ArrayList<>();
        Map<String, SupplierProcessVo> processToSupplierMap = new HashMap<>();
        
        for (String processName : processNames) {
            List<SupplierProcessVo> suppliers = processSuppliersMap.get(processName);
            log.info("工序 '{}' 有 {} 个供应商", processName, suppliers.size());
            
            // 如果某个工序只有一个供应商，直接选择该供应商
            if (suppliers.size() == 1) {
                SupplierProcessVo supplier = suppliers.get(0);
                processToSupplierMap.put(processName, supplier);
                log.info("工序 '{}' 只有一个供应商: {}, 直接选择", processName, supplier.getSupplierName());
                continue;
            }
            
            // 构建成本矩阵
            int n = suppliers.size();
            double[][] costMatrix = new double[n][n];
            double[] scores = new double[n];
            
            for (int i = 0; i < n; i++) {
                SupplierProcessVo supplier = suppliers.get(i);
                
                // 计算供应商评分 (权重可以根据业务需求调整)
                double reputationWeight = 0.5;  // 声誉权重
                double breachCountWeight = 0.3; // 违约次数权重
                double cycleWeight = 0.2;       // 生产周期权重
                
                // 归一化处理各项指标
                double normalizedReputation = supplier.getReputation() / 10.0; // 假设声誉满分为10
                double normalizedBreachCount = 1.0 - Math.min(supplier.getBreachCount(), 10) / 10.0; // 违约次数越少越好
                double normalizedCycle = 1.0 - Math.min(supplier.getProductionCycle(), 30) / 30.0;  // 生产周期越短越好
                
                // 计算综合评分
                double score = reputationWeight * normalizedReputation + 
                              breachCountWeight * normalizedBreachCount + 
                              cycleWeight * normalizedCycle;
                
                scores[i] = score;
                log.info("供应商 '{}' 的评分: {} (声誉: {}, 违约次数: {}, 生产周期: {})",
                        supplier.getSupplierName(), score, 
                        supplier.getReputation(), supplier.getBreachCount(), supplier.getProductionCycle());
                
                // 填充成本矩阵 (负的评分，因为我们要最小化成本)
                for (int j = 0; j < n; j++) {
                    costMatrix[i][j] = -score;
                }
            }
            
            // 运行Kuhn-Munkres算法
            KuhnMunkresAlgorithm km = new KuhnMunkresAlgorithm(costMatrix);
            int[] assignment = km.execute();
            
            // 获取最优供应商
            SupplierProcessVo bestSupplier = suppliers.get(assignment[0]);
            processToSupplierMap.put(processName, bestSupplier);
            log.info("工序 '{}' 的最优供应商: {} (评分: {})", 
                    processName, bestSupplier.getSupplierName(), scores[assignment[0]]);
        }
        
        // 将结果整合为最终的供应商列表
        // 按照特定的工序顺序组织结果：原料准备、织造、印染、缝制、包装
        String[] orderedProcesses = {"原料准备", "织造", "印染", "缝制", "包装"};
        
        for (String process : orderedProcesses) {
            if (processToSupplierMap.containsKey(process)) {
                optimalSuppliers.add(processToSupplierMap.get(process));
                log.info("添加工序 '{}' 的最优供应商: {}", process, processToSupplierMap.get(process).getSupplierName());
            }
        }
        
        // 处理可能的特殊情况：如果一个供应商可以处理多个工序
        // 例如："织造,印染" 或 "缝制,包装"
        if (optimalSuppliers.isEmpty()) {
            log.info("按单个工序没有找到匹配，尝试查找组合工序的供应商");
            // 如果按单个工序没有找到匹配，尝试查找组合工序的供应商
            for (SupplierProcessVo supplier : supplierProcessVos) {
                if (supplier.getProcess().contains(",")) {
                    optimalSuppliers.add(supplier);
                    log.info("添加组合工序供应商: {} (工序: {})", supplier.getSupplierName(), supplier.getProcess());
                }
            }
        }
        
        log.info("最终选择了 {} 个供应商", optimalSuppliers.size());
        return optimalSuppliers;
    }

    @Override
    public Integer querySupplierStatus() {
        String deptName = tokenService.getLoginUser(ServletUtils.getRequest()).getUser().getDept().getDeptName();

        SupplierProcess supplierProcess = supplierProcessMapper.querySupplierStatus(deptName);
        if (supplierProcess == null) {
            return 0;
        }
        if (supplierProcess.getProcess().equals("原料生产"))
        {
            return 1;
        }
        if (supplierProcess.getProcess().equals("织造,印染")) {
            return 2;
        }
        if (supplierProcess.getProcess().equals("缝制,包装")) {
            return 3;
        }
        return 0;
    }

    /**
     * Kuhn-Munkres算法实现类
     * 用于解决二分图的最优匹配问题
     */
    private static class KuhnMunkresAlgorithm {
        private double[][] costMatrix; // 成本矩阵
        private int n;                // 矩阵维度
        private double[] labelX;      // X集合的标签
        private double[] labelY;      // Y集合的标签
        private int[] matchX;         // X集合的匹配
        private int[] matchY;         // Y集合的匹配
        private boolean[] visitedX;   // 访问标记
        private boolean[] visitedY;   // 访问标记
        private double INF = Double.MAX_VALUE;
        
        public KuhnMunkresAlgorithm(double[][] costMatrix) {
            this.n = costMatrix.length;
            this.costMatrix = new double[n][n];
            
            // 复制成本矩阵
            for (int i = 0; i < n; i++) {
                System.arraycopy(costMatrix[i], 0, this.costMatrix[i], 0, n);
            }
            
            this.labelX = new double[n];
            this.labelY = new double[n];
            this.matchX = new int[n];
            this.matchY = new int[n];
            this.visitedX = new boolean[n];
            this.visitedY = new boolean[n];
        }
        
        /**
         * 执行Kuhn-Munkres算法
         * @return 最优匹配结果
         */
        public int[] execute() {
            // 初始化标签
            for (int i = 0; i < n; i++) {
                labelX[i] = Double.NEGATIVE_INFINITY;
                labelY[i] = 0;
                matchX[i] = -1;
                matchY[i] = -1;
                
                // 找出每行的最大值作为X的初始标签
                for (int j = 0; j < n; j++) {
                    labelX[i] = Math.max(labelX[i], costMatrix[i][j]);
                }
            }
            
            // 寻找完美匹配
            for (int i = 0; i < n; i++) {
                while (true) {
                    // 重置访问标记
                    Arrays.fill(visitedX, false);
                    Arrays.fill(visitedY, false);
                    
                    if (findAugmentingPath(i)) {
                        break;
                    }
                    
                    // 更新标签
                    double delta = INF;
                    for (int x = 0; x < n; x++) {
                        if (visitedX[x]) {
                            for (int y = 0; y < n; y++) {
                                if (!visitedY[y]) {
                                    delta = Math.min(delta, labelX[x] + labelY[y] - costMatrix[x][y]);
                                }
                            }
                        }
                    }
                    
                    if (delta == INF) {
                        break; // 无法找到增广路径
                    }
                    
                    // 更新X集合的标签
                    for (int x = 0; x < n; x++) {
                        if (visitedX[x]) {
                            labelX[x] -= delta;
                        }
                    }
                    
                    // 更新Y集合的标签
                    for (int y = 0; y < n; y++) {
                        if (visitedY[y]) {
                            labelY[y] += delta;
                        }
                    }
                }
            }
            
            return matchX;
        }
        
        /**
         * 寻找增广路径
         * @param start 起始点
         * @return 是否找到增广路径
         */
        private boolean findAugmentingPath(int start) {
            visitedX[start] = true;
            
            for (int y = 0; y < n; y++) {
                if (visitedY[y]) {
                    continue;
                }
                
                double slack = labelX[start] + labelY[y] - costMatrix[start][y];
                
                if (Math.abs(slack) < 1e-9) { // 相等子图中的边
                    visitedY[y] = true;
                    
                    if (matchY[y] == -1 || findAugmentingPath(matchY[y])) {
                        matchX[start] = y;
                        matchY[y] = start;
                        return true;
                    }
                }
            }
            
            return false;
        }
    }
}
