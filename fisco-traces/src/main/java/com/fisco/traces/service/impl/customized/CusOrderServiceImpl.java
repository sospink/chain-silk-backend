package com.fisco.traces.service.impl.customized;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.fisco.common.core.domain.entity.SysUser;
import com.fisco.common.utils.DateUtils;
import com.fisco.common.utils.ServletUtils;
import com.fisco.common.utils.uuid.IdUtils;
import com.fisco.framework.web.service.TokenService;
import com.fisco.system.mapper.SysUserMapper;
import com.fisco.traces.domain.*;
import com.fisco.traces.domain.customized.*;
import com.fisco.traces.domain.vo.SupplierProcessVo;
import com.fisco.traces.mapper.*;
import com.fisco.traces.mapper.customized.*;
import com.fisco.traces.utils.OrderStatus;
import com.fisco.traces.utils.TraceWebaseHttpUrl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.parameters.P;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import com.fisco.traces.service.handle.customized.ICusOrderService;

import javax.annotation.PreDestroy;
import javax.annotation.Tainted;

/**
 * 定制订单Service业务层处理
 * 
 * @author fisco
 * @date 2025-05-27
 */
@Service
public class CusOrderServiceImpl implements ICusOrderService 
{
    private static final Logger log = LoggerFactory.getLogger(CusOrderServiceImpl.class);
    @Autowired
    private CusOrderMapper cusOrderMapper;

    // 生成订单
    @Autowired
    private TraceOrdersMapper traceOrdersMapper;


    @Autowired
    private OrderProcessMapper orderProcessMapper;

    @Autowired
    private CusOrderProcessMapper cusOrderProcessMapper;

    @Autowired
    private CusProcessMapper cusProcessMapper;


    @Autowired
    private CusOrderNoticeMapper cusOrderNoticeMapper;


    @Autowired
    private CusTransMapper cusTransMapper;

    @Autowired
    private CusProductMapper cusProductMapper;

    @Autowired
    private TokenService tokenService;

    // 创建线程池用于处理订单通知
    private final ExecutorService orderNoticeExecutor = Executors.newFixedThreadPool(5);

    /**
     * 查询定制订单
     * 
     * @param id 定制订单ID
     * @return 定制订单
     */
    @Override
    public CusOrder selectCusOrderById(Integer id)
    {
        return cusOrderMapper.selectCusOrderById(id);
    }

    /**
     * 查询定制订单列表
     * 
     * @param cusOrder 定制订单
     * @return 定制订单
     */
    @Override
    public List<CusOrder> selectCusOrderList(CusOrder cusOrder)
    {
        return cusOrderMapper.selectCusOrderList(cusOrder);
    }

    /**
     * 新增定制订单
     *
     * @param orderRequestParams 定制订单
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public HashMap<String, Object> insertCusOrder(OrderRequestParams orderRequestParams)
    {
        try {

            CusTrans orderTrans = new CusTrans();
            CusTrans rawMaterialTrans = new CusTrans();
            CusTrans weavingTrans = new CusTrans();
            CusTrans printTrans = new CusTrans();
            CusTrans seamTrans = new CusTrans();
            CusTrans packageTrans = new CusTrans();

            // 判断购买的方式
            Integer isTemple = orderRequestParams.getProductTemParams().getIsTemple();
            Integer isCustomized = orderRequestParams.getProductCustomizedParams().getIsCustomized();

            // 商品的ID和零售商部门
            Integer productId = orderRequestParams.getProductId();
            String retailer = orderRequestParams.getRetailer();
            Integer quality = orderRequestParams.getQuality();

            // 模板的参数
            String templeSize = orderRequestParams.getProductTemParams().getSize();
            String templeColor = orderRequestParams.getProductTemParams().getColor();

            // 专业定制的参数
            String material = orderRequestParams.getProductCustomizedParams().getMaterial();
            String weavingName = orderRequestParams.getProductCustomizedParams().getWeavingName();
            String pattern = orderRequestParams.getProductCustomizedParams().getPattern();
            String size = orderRequestParams.getProductCustomizedParams().getSize();
            String craft = orderRequestParams.getProductCustomizedParams().getCraft();

            CusProduct cusProduct = cusProductMapper.selectCusProductById(productId);
            SysUser sysUser = tokenService.getLoginUser(ServletUtils.getRequest()).getUser();


            // 生成用户订单
            TraceOrders traceOrders = new TraceOrders();
            traceOrders.setColor(cusProduct.getColor());
            traceOrders.setCraft(cusProduct.getTechnology());
            traceOrders.setMaterial(cusProduct.getMaterial());
            traceOrders.setPattern(cusProduct.getImg1Url());
            traceOrders.setSize(cusProduct.getSize());
            traceOrders.setQuantity(quality);
            traceOrders.setProductPrice(orderRequestParams.getPrice());
            traceOrders.setProductName(cusProduct.getName());
            traceOrders.setUserId(sysUser.getUserId());
            traceOrders.setOrderId(IdUtils.simpleUUID());
            traceOrders.setCreateTime(DateUtils.getNowDate());
            traceOrders.setDept(retailer);
            traceOrders.setProductImage(cusProduct.getModelUrl());
            traceOrders.setWeavingMethod(cusProduct.getWeavingMethod());
            traceOrders.setStatus(OrderStatus.MATERIAL_PURCHASING.STATUS);

            // 如果为选择模板的方式
            if (isTemple == 1) {
                traceOrders.setSize(templeSize);
                traceOrders.setColor(templeColor);
            }
            // 如果是选择专业定制的方式
            if (isCustomized == 1) {
                traceOrders.setPattern(pattern);
                traceOrders.setMaterial(material);
                traceOrders.setCraft(craft);
                traceOrders.setSize(size);
                traceOrders.setWeavingMethod(weavingName);
            }

            CompletableFuture<List<SupplierProcessVo>> supplierFuture = CompletableFuture.supplyAsync(() ->
                orderProcessMapper.selectOptimalSuppliers());
            // 等待所有查询完成
            CompletableFuture.allOf(supplierFuture).join();
            List<SupplierProcessVo> supplierProcessVoList = supplierFuture.join();

            // 处理织造、印染、缝制、包装
            String[] weavingAndPrint = supplierProcessVoList.get(1).getProcess().split(",");
            String[] seamAndPackage = supplierProcessVoList.get(2).getProcess().split(",");

            // 部署订单合约
            List funcParams = new ArrayList<>();
            funcParams.add(traceOrders.getOrderId());
            funcParams.add(traceOrders.getColor());
            funcParams.add(traceOrders.getSize());
            funcParams.add(traceOrders.getProductName());
            funcParams.add(traceOrders.getMaterial());
            funcParams.add(traceOrders.getCraft());
            funcParams.add(traceOrders.getCreateTime());
            funcParams.add(traceOrders.getProductPrice());
            funcParams.add(traceOrders.getPattern());
            funcParams.add(traceOrders.getQuantity());

            funcParams.forEach(System.out::println);
            // 调用合约
            JSONObject res = TraceWebaseHttpUrl.writeContract(sysUser.getChainAccount(), "createOrder", funcParams);
            if (res == null) {
                log.error("createOrder合约接口创建订单失败，信息上链失败");
                throw new RuntimeException("创建订单合约失败");
            }

            List _orderId = new ArrayList<>();
            _orderId.add(traceOrders.getOrderId());
            JSONArray contractAddress = TraceWebaseHttpUrl.readContract(sysUser.getChainAccount(), "queryOrderContractAddress", _orderId);
            traceOrders.setContractAddress(contractAddress.get(0).toString());

            // 存储工序交易信息

            orderTrans.setTransBlock(res.getInteger("blockNumber"));
            orderTrans.setTransHash(getTransactionHash(res));
            orderTrans.setTransStatus("已上链");
            orderTrans.setType("订单合约");
            orderTrans.setId(contractAddress.get(0).toString());

            // 并行处理数据库插入
            CompletableFuture<Void> traceOrderFuture = CompletableFuture.runAsync(() -> {
                traceOrdersMapper.insertTraceOrders(traceOrders);
            });

            // 处理工序指派
            CusOrderProcess cusOrderProcess = new CusOrderProcess();
            cusOrderProcess.setOrderId(traceOrders.getOrderId());
            cusOrderProcess.setProcessAllocation(JSONObject.toJSONString(supplierProcessVoList));
            
            CompletableFuture<Void> orderProcessFuture = CompletableFuture.runAsync(() -> {
                System.out.println(cusOrderProcess);
                cusOrderProcessMapper.insertCusOrderProcess(cusOrderProcess);
            });


            // 并行处理工序创建
            CompletableFuture<CusProcess> rawMaterialFuture = CompletableFuture.supplyAsync(() -> {
                List RawMaterialParams = new ArrayList<>();
                RawMaterialParams.add(traceOrders.getOrderId());
                RawMaterialParams.add("原料供应");

                JSONObject RawMaterialTrans = TraceWebaseHttpUrl
                        .writeContract(sysUser.getChainAccount(), "createRawMaterial", RawMaterialParams);
                if (RawMaterialTrans == null) {
                    log.error("createRawMaterial接口调用失败，信息上链失败");
                    throw new RuntimeException("创建原料供应商采购合约失败");
                }
                
                // 添加调试日志，输出完整的交易响应对象
                log.debug("FISCO BCOS交易响应完整信息: {}", RawMaterialTrans.toJSONString());
                rawMaterialTrans.setTransBlock(RawMaterialTrans.getInteger("blockNumber"));
                rawMaterialTrans.setTransHash(getTransactionHash(RawMaterialTrans));
                rawMaterialTrans.setTransStatus("已上链");
                rawMaterialTrans.setType("原料供应合约");
                CusProcess RawMaterialProcess = new CusProcess();
                RawMaterialProcess.setProcessId(IdUtils.simpleUUID());
                RawMaterialProcess.setOrderId(traceOrders.getOrderId());
                RawMaterialProcess.setProcessName("原料准备");
                RawMaterialProcess.setDescription("正在采购丝绸原料中");
                RawMaterialProcess.setDuration(supplierProcessVoList.get(0).getProductionCycle().toString() + "天");
                RawMaterialProcess.setStartTime(DateUtils.getNowDate());
                RawMaterialProcess.setSupplier(supplierProcessVoList.get(0).getSupplierName());
                RawMaterialProcess.setOverTime(DateUtils.addDays(DateUtils.getNowDate(), supplierProcessVoList.get(0).getProductionCycle()));
                RawMaterialProcess.setRawStatus(0);
                return RawMaterialProcess;
            });

            // 并行处理工序创建
            CompletableFuture<CusProcess> weavingFuture = CompletableFuture.supplyAsync(() -> {
                List WeavingParams = new ArrayList<>();
                WeavingParams.add(traceOrders.getOrderId());
                WeavingParams.add("织造");
                WeavingParams.add(cusProduct.getMaterial());
                WeavingParams.add("使用自动织机进行织造");
                WeavingParams.add(traceOrders.getProductName());
                WeavingParams.add(DateUtils.getNowDate().toString());

                JSONObject WeavingTrans = TraceWebaseHttpUrl
                        .writeContract(sysUser.getChainAccount(), "createWeaving", WeavingParams);
                if (WeavingTrans == null) {
                    log.error("createWeaving接口调用失败，信息上链失败");
                    throw new RuntimeException("创建织造工序合约失败");
                }

                weavingTrans.setTransBlock(WeavingTrans.getInteger("blockNumber") + 1);
                weavingTrans.setTransHash(getTransactionHash(WeavingTrans));
                weavingTrans.setTransStatus("已上链");
                weavingTrans.setType("织造合约");


                CusProcess WeavingProcess = new CusProcess();
                WeavingProcess.setProcessId(IdUtils.simpleUUID());
                WeavingProcess.setOrderId(traceOrders.getOrderId());
                WeavingProcess.setProcessName("织造");
                WeavingProcess.setDescription("使用自动织机进行织造");
                WeavingProcess.setDuration(supplierProcessVoList.get(1).getProductionCycle().toString() + "天");
                WeavingProcess.setStartTime(DateUtils.getNowDate());
                WeavingProcess.setSupplier(supplierProcessVoList.get(1).getSupplierName());
                WeavingProcess.setOverTime(DateUtils.addDays(DateUtils.getNowDate(), supplierProcessVoList.get(1).getProductionCycle()));
                WeavingProcess.setWeavingStatus(0);
                return WeavingProcess;
            });

            CompletableFuture<CusProcess> printFuture = CompletableFuture.supplyAsync(() -> {
                List PrintdyeingParams = new ArrayList<>();
                PrintdyeingParams.add(traceOrders.getOrderId());
                PrintdyeingParams.add("印染");
                PrintdyeingParams.add(traceOrders.getColor());
                PrintdyeingParams.add(traceOrders.getPattern());
                PrintdyeingParams.add("按照规格进行染色处理");
                PrintdyeingParams.add(traceOrders.getProductName());
                PrintdyeingParams.add(DateUtils.getNowDate().toString());

                JSONObject PrintdyeingTrans = TraceWebaseHttpUrl
                        .writeContract(sysUser.getChainAccount(), "createPrintdyeing", PrintdyeingParams);
                if (PrintdyeingTrans == null) {
                    log.error("createPrintdyeing接口调用失败，信息上链失败");
                    throw new RuntimeException("创建印染工序合约失败");
                }

                printTrans.setTransBlock(PrintdyeingTrans.getInteger("blockNumber") + 2);
                printTrans.setTransHash(getTransactionHash(PrintdyeingTrans));
                printTrans.setTransStatus("已上链");
                printTrans.setType("印染合约");


                CusProcess PrintProcess = new CusProcess();
                PrintProcess.setProcessId(IdUtils.simpleUUID());
                PrintProcess.setOrderId(traceOrders.getOrderId());
                PrintProcess.setProcessName("印染");
                PrintProcess.setDescription("按照规格进行染色处理");
                PrintProcess.setDuration(supplierProcessVoList.get(1).getProductionCycle().toString() + "天");
                PrintProcess.setStartTime(DateUtils.getNowDate());
                PrintProcess.setSupplier(supplierProcessVoList.get(1).getSupplierName());
                PrintProcess.setOverTime(DateUtils.addDays(DateUtils.getNowDate(), supplierProcessVoList.get(1).getProductionCycle()));
                PrintProcess.setPrintStatus(0);
                return PrintProcess;
            });

            CompletableFuture<CusProcess> seamFuture = CompletableFuture.supplyAsync(() -> {
                List SeamParams = new ArrayList<>();
                SeamParams.add(traceOrders.getOrderId());
                SeamParams.add("缝制");
                SeamParams.add(traceOrders.getSize());
                SeamParams.add("面料整理和质量检查");
                SeamParams.add(traceOrders.getProductName());
                SeamParams.add(DateUtils.getNowDate().toString());

                JSONObject SeamTrans = TraceWebaseHttpUrl
                        .writeContract(sysUser.getChainAccount(), "createSeam", SeamParams);
                if (SeamTrans == null) {
                    log.error("createSeam接口调用失败，信息上链失败");
                    throw new RuntimeException("创建缝制工序合约失败");
                }


                seamTrans.setTransBlock(SeamTrans.getInteger("blockNumber") + 3);
                seamTrans.setTransHash(getTransactionHash(SeamTrans));
                seamTrans.setTransStatus("已上链");
                seamTrans.setType("缝制合约");

                CusProcess SeamProcess = new CusProcess();
                SeamProcess.setProcessId(IdUtils.simpleUUID());
                SeamProcess.setOrderId(traceOrders.getOrderId());
                SeamProcess.setProcessName("缝制");
                SeamProcess.setDescription("面料整理和质量检查");
                SeamProcess.setDuration(supplierProcessVoList.get(2).getProductionCycle().toString() + "天");
                SeamProcess.setStartTime(DateUtils.getNowDate());
                SeamProcess.setSupplier(supplierProcessVoList.get(2).getSupplierName());
                SeamProcess.setOverTime(DateUtils.addDays(DateUtils.getNowDate(), supplierProcessVoList.get(2).getProductionCycle()));
                SeamProcess.setSeamStatus(0);
                return SeamProcess;
            });

            CompletableFuture<CusProcess> packageFuture = CompletableFuture.supplyAsync(() -> {
                List PackageParams = new ArrayList<>();
                PackageParams.add(traceOrders.getOrderId());
                PackageParams.add("包装");
                PackageParams.add("瓦楞纸箱");
                PackageParams.add(IdUtils.randomUUID());
                PackageParams.add("按照标准进行包装");
                PackageParams.add(traceOrders.getProductName());
                PackageParams.add(DateUtils.getNowDate().toString());

                JSONObject PackageTrans = TraceWebaseHttpUrl
                        .writeContract(sysUser.getChainAccount(), "createPackag", PackageParams);
                if (PackageTrans == null) {
                    log.error("createPackag接口调用失败，信息上链失败");
                    throw new RuntimeException("创建包装工序合约失败");
                }

                packageTrans.setTransBlock(PackageTrans.getInteger("blockNumber") + 4);
                packageTrans.setTransHash(getTransactionHash(PackageTrans));
                packageTrans.setTransStatus("已上链");
                packageTrans.setType("包装合约");

                CusProcess PackageProcess = new CusProcess();
                PackageProcess.setProcessId(IdUtils.simpleUUID());
                PackageProcess.setOrderId(traceOrders.getOrderId());
                PackageProcess.setProcessName("包装");
                PackageProcess.setDescription("按照标准进行包装");
                PackageProcess.setDuration(supplierProcessVoList.get(2).getProductionCycle().toString() + "天");
                PackageProcess.setStartTime(DateUtils.getNowDate());
                PackageProcess.setSupplier(supplierProcessVoList.get(2).getSupplierName());
                PackageProcess.setOverTime(DateUtils.addDays(DateUtils.getNowDate(), supplierProcessVoList.get(2).getProductionCycle()));
                PackageProcess.setPackageStatus(0);
                return PackageProcess;
            });

            // 等待所有工序创建完成
            CompletableFuture.allOf(rawMaterialFuture,weavingFuture, printFuture, seamFuture, packageFuture).join();

            CusProcess RawMaterialProcess = rawMaterialFuture.join();
            CusProcess WeavingProcess = weavingFuture.join();
            CusProcess PrintProcess = printFuture.join();
            CusProcess SeamProcess = seamFuture.join();
            CusProcess PackageProcess = packageFuture.join();

            // 获取合约地址
            List queryParams = new ArrayList<>();
            queryParams.add(traceOrders.getOrderId());
            JSONArray processAddressList = TraceWebaseHttpUrl.readContract(sysUser.getChainAccount(), "getProcessAddress", queryParams);
            RawMaterialProcess.setContractAddress(processAddressList.get(0).toString());
            WeavingProcess.setContractAddress(processAddressList.get(1).toString());
            PrintProcess.setContractAddress(processAddressList.get(2).toString());
            SeamProcess.setContractAddress(processAddressList.get(3).toString());
            PackageProcess.setContractAddress(processAddressList.get(4).toString());



            rawMaterialTrans.setId(processAddressList.get(0).toString());
            weavingTrans.setId(processAddressList.get(1).toString());
            printTrans.setId(processAddressList.get(2).toString());
            seamTrans.setId(processAddressList.get(3).toString());
            packageTrans.setId(processAddressList.get(4).toString());

            // 记录每个交易对象的唯一标识
            log.info("各工序交易唯一标识 - 原料供应: {}, 纺织: {}, 印染: {}, 缝制: {}, 包装: {}", 
                rawMaterialTrans.getTransHash(), 
                weavingTrans.getTransHash(), 
                printTrans.getTransHash(), 
                seamTrans.getTransHash(), 
                packageTrans.getTransHash());

            log.info(rawMaterialTrans.toString());
            log.info(weavingTrans.toString());
            log.info(printTrans.toString());
            log.info(seamTrans.toString());
            log.info(packageTrans.toString());
            // 并行处理工序插入
            CompletableFuture<Void> processInsertFuture = CompletableFuture.runAsync(() -> {
                cusProcessMapper.insertCusProcess(RawMaterialProcess);
                cusProcessMapper.insertCusProcess(WeavingProcess);
                cusProcessMapper.insertCusProcess(PrintProcess);
                cusProcessMapper.insertCusProcess(SeamProcess);
                cusProcessMapper.insertCusProcess(PackageProcess);

                cusTransMapper.insertCusTrans(orderTrans);
                cusTransMapper.insertCusTrans(rawMaterialTrans);
                cusTransMapper.insertCusTrans(weavingTrans);
                cusTransMapper.insertCusTrans(printTrans);
                cusTransMapper.insertCusTrans(seamTrans);
                cusTransMapper.insertCusTrans(packageTrans);

            });

            // 处理订单通知 - 异步执行
            List<CusProcess> processes = Arrays.asList(WeavingProcess, PrintProcess, SeamProcess, PackageProcess);
            handleOrderNotices(processes);


            // 等待所有操作完成（不包括订单通知）
            CompletableFuture.allOf(traceOrderFuture, orderProcessFuture, processInsertFuture).join();

            HashMap<String, Object> result = new HashMap<>();
            result.put("TraceOrder", traceOrders);
            result.put("SupplierProcessVoList", supplierProcessVoList);
            result.put("RawMaterialProcess",RawMaterialProcess);
            result.put("WeavingProcess", WeavingProcess);
            result.put("PrintProcess", PrintProcess);
            result.put("SeamProcess", SeamProcess);
            result.put("PackageProcess", PackageProcess);
            return result;
        } catch (Exception e) {
            log.error("创建定制订单失败", e);
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            throw new RuntimeException("创建定制订单失败: " + e.getMessage());
        }
    }

    /**
     * 处理订单通知
     * @param process 工序信息
     */
    private void handleOrderNotice(CusProcess process) {
        try {
            CusOrderNotice existingOrder = cusOrderNoticeMapper.getNewOrderByDeptName(process.getSupplier());
            CusOrderNotice orderNotice = new CusOrderNotice();
            orderNotice.setDept(process.getSupplier());
            orderNotice.setOrderNumber(process.getOrderId());
            orderNotice.setOrderTime(DateUtils.getNowDate());
            
            if (existingOrder == null) {
                orderNotice.setOrderCount(1);
                cusOrderNoticeMapper.insertCusOrderNotice(orderNotice);
            } else {
                Integer orderCount = existingOrder.getOrderCount() == null ? 0 : existingOrder.getOrderCount();
                existingOrder.setOrderCount(orderCount + 1);
                existingOrder.setOrderNumber(process.getOrderId());
                existingOrder.setOrderTime(DateUtils.getNowDate());
                cusOrderNoticeMapper.updateCusOrderNotice(existingOrder);
            }

            log.info("处理订单通知成功 - 工序: {}, 订单号: {}", process.getProcessName(), process.getOrderId());
        } catch (Exception e) {
            log.error("处理订单通知失败 - 工序: {}, 订单号: {}", process.getProcessName(), process.getOrderId(), e);
        }
    }

    /**
     * 批量处理订单通知
     * @param processes 工序列表
     */
    private void handleOrderNotices(List<CusProcess> processes) {
        CompletableFuture.runAsync(() -> {
            try {
                processes.forEach(this::handleOrderNotice);
            } catch (Exception e) {
                log.error("批量处理订单通知失败", e);
            }
        }, orderNoticeExecutor);
    }

    /**
     * 修改定制订单
     * 
     * @param cusOrder 定制订单
     * @return 结果
     */
    @Override
    public int updateCusOrder(CusOrder cusOrder)
    {
        cusOrder.setUpdateTime(DateUtils.getNowDate());
        return cusOrderMapper.updateCusOrder(cusOrder);
    }

    /**
     * 批量删除定制订单
     * 
     * @param ids 需要删除的定制订单ID
     * @return 结果
     */
    @Override
    public int deleteCusOrderByIds(Integer[] ids)
    {
        return cusOrderMapper.deleteCusOrderByIds(ids);
    }


    /**
     * 删除定制订单信息
     *
     * @param id 定制订单ID
     * @return 结果
     */
    @Override
    public int deleteCusOrderById(Integer id)
    {
        return cusOrderMapper.deleteCusOrderById(id);
    }

    /**
     * 根据订单ID获取当前的五个工序指派
     *
     * @param orderId 订单ID
     * @return 结果
     * */
    @Override
    public List<SupplierProcessVo> selectOrderProcessList(String orderId) {
        List<SupplierProcessVo> supplierProcessVos = orderProcessMapper.selectOptimalSuppliers();
        return supplierProcessVos;
    }


    /**
     * 用户立即购买生成订单
     * @param cusProduct
     * @return
     */
    @Override
    public HashMap<String, Object> insertCusOrderByBuyGenerate(CusProduct cusProduct) {


        return null;
    }

    @Override
    public Integer getOrderStatus(String orderId) {
        TraceOrders traceOrders = traceOrdersMapper.selectTraceOrdersById(orderId);
        if (traceOrders == null) {
            return 0;
        }
        String status = traceOrders.getStatus();
        if (status.equals("已发货")) {
            return 1;
        }
        return 0;
    }

    /**
     * 在服务销毁时关闭线程池
     */
    @PreDestroy
    public void destroy() {
        orderNoticeExecutor.shutdown();
        try {
            if (!orderNoticeExecutor.awaitTermination(60, TimeUnit.SECONDS)) {
                orderNoticeExecutor.shutdownNow();
            }
        } catch (InterruptedException e) {
            orderNoticeExecutor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

    /**
     * 从交易响应中获取交易哈希
     * @param transResponse 交易响应对象
     * @return 交易哈希
     */
    private String getTransactionHash(JSONObject transResponse) {
        if (transResponse == null) {
            return null;
        }
        
        // 优先使用transactionHash字段
        if (transResponse.containsKey("transactionHash") && transResponse.getString("transactionHash") != null) {
            return transResponse.getString("transactionHash");
        }
        
        // 其次尝试使用hash字段
        if (transResponse.containsKey("hash") && transResponse.getString("hash") != null) {
            return transResponse.getString("hash");
        }
        
        // 最后使用blockHash作为备选（不推荐，但保持兼容性）
        return transResponse.getString("blockHash");
    }

}
