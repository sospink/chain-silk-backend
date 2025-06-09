package com.fisco.traces.service.impl.silk;

import com.alibaba.fastjson.JSONObject;
import com.fisco.common.core.domain.entity.SysUser;
import com.fisco.system.mapper.SysUserMapper;
import com.fisco.traces.domain.silk.OperationRecord;
import com.fisco.traces.domain.silk.ProductionInfo;
import com.fisco.traces.domain.silk.TraceTask;
import com.fisco.traces.domain.vo.CropsVo;
import com.fisco.traces.domain.vo.ProductVo;
import com.fisco.traces.mapper.silk.*;
import com.fisco.traces.service.handle.silk.ProductService;
import com.fisco.traces.utils.TraceWebaseHttpUrl;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

@Service
@Log4j2
public class ProductServiceImpl implements ProductService {
    @Autowired
    private TraceTransportMapper traceTransportMapper;
    @Autowired
    private TraceTaskMapper traceTaskMapper;
    @Autowired
    private TraceUserCropsMapper traceUserCropsMapper;

    @Autowired
    private OperationRecordMapper operationRecordMapper;

    @Autowired
    private ProductionInfoMapper productionInfoMapper;
    @Autowired
    private SysUserMapper sysUserMapper;

    @Override
    public List<CropsVo> queryCropsList(Integer deptId) {
        return traceTransportMapper.queryCropsList(deptId);
    }

    @Override
    public List<ProductVo> queryRetailerProductList(Integer deptId) {
        List<CropsVo> cropsVos = traceTransportMapper.queryCropsList(deptId);
        List<ProductVo> productVoList=new ArrayList<>();
        for (CropsVo cropsVo : cropsVos) {
            String cropsId = cropsVo.getCropsId();
            ProductionInfo productionInfo = productionInfoMapper.selectByCropsId(cropsId);
            ProductVo productVo=new ProductVo();
            productVo.setCropsId(cropsVo.getCropsId());
            productVo.setProductId(productionInfo.getId());
            productVo.setProductName(productionInfo.getProductName());
            productVo.setFarmerNickName(cropsVo.getFarmerNickName());
            productVo.setFarmerTel(cropsVo.getFarmerTel());
            productVo.setFarmerDept(cropsVo.getFarmerDept());
            productVo.setTime(cropsVo.getTime());
            productVo.setRetailerReceiveStatus(cropsVo.getRetailerReceiveStatus());
            productVoList.add(productVo);
        }
        return productVoList;
    }


    @Override
    public List<OperationRecord> queryOperationByCropsId(String cropsId){
        return operationRecordMapper.queryOperationByCropsId(cropsId);
    }


    @Override
    public int addTask(TraceTask traceTask) {
        return traceTaskMapper.insertSelective(traceTask);
    }

    @Override
    public Boolean createOperation(OperationRecord record){
        operationRecordMapper.insert(record);
        return saveProductProcess2Chain(record);
    }

    @Override
    public Boolean createProductInfo(ProductionInfo productionInfo){
        productionInfoMapper.insert(productionInfo);
        return saveProductInfo2Chain(productionInfo);
    }

    @Override
    public ProductionInfo queryProductInfoByCropsId(String cropsId){
        return productionInfoMapper.selectByCropsId(cropsId);
    }

    @Override
    public int updateMachingStatus(CropsVo cropsVo) {
        return traceUserCropsMapper.updateMachingStatus(cropsVo);
    }

    @Override
    public TraceTask queryTaskByCropsId(String cropsId) {
        return traceTaskMapper.queryTaskByCropsId(cropsId);
    }

    @Override
    public int updateProductWriteStatus(String cropsId) {
        return traceUserCropsMapper.updateProductWriteStatus(cropsId);
    }

    @Override
    public List<TraceTask> queryTaskList() {
        return traceTaskMapper.queryTaskList();
    }

    @Override
    public int productOutFactory(String cropsId) {
        return traceUserCropsMapper.productOutFactory(cropsId);
    }

    @Override
    public List<HashMap<String, Object>> queryRetailerProductListOptions(Integer deptId) {
        List<CropsVo> cropsVos = traceTransportMapper.queryCropsList(deptId);
        List<HashMap<String, Object>> productVoList = new ArrayList<>();
        for (CropsVo cropsVo : cropsVos) {
            String cropsId = cropsVo.getCropsId();
            HashMap<String, Object> productVo = new HashMap<>();
            productVo.put("cropsId", cropsId);
            productVoList.add(productVo);
        }
        return productVoList;

    }

    private Boolean saveProductInfo2Chain(ProductionInfo productionInfo) {
        List funcParams = new ArrayList<>(); //创建参数列表
        funcParams.add(productionInfo.getId());
        funcParams.add(productionInfo.getCreateTime());
        funcParams.add(productionInfo.getCropsId());
        funcParams.add(productionInfo.getProductName());
        funcParams.add(productionInfo.getIngredient());
        funcParams.add(productionInfo.getQualityLevel());
        funcParams.add(productionInfo.getSize());
        funcParams.add(productionInfo.getApplicableScene());
        funcParams.add(productionInfo.getProductionWorkshop());
        funcParams.add(productionInfo.getProductionHours());
        funcParams.add(productionInfo.getProductPhotoUrl());

        SysUser sysUser = sysUserMapper.selectUserByUserName(productionInfo.getUserName());
        JSONObject res = TraceWebaseHttpUrl.writeContract(sysUser.getChainAccount(), "createProductionInfo", funcParams);
        if (res == null) {
            log.info("createProductionInfo发布失败：发布信息上链失败");
            return false;
        }
        return true;
    }

    private Boolean saveProductProcess2Chain(OperationRecord operationRecord) {
        List funcParams = new ArrayList<>(); //创建参数列表
        funcParams.add(operationRecord.getId());
        funcParams.add(operationRecord.getCropsId());
        funcParams.add(operationRecord.getNickName());
        funcParams.add(operationRecord.getPhoneNumber());
        funcParams.add(operationRecord.getOperationDate());
        funcParams.add(operationRecord.getWorkContent());
        funcParams.add(operationRecord.getRemarks());
        funcParams.add(operationRecord.getOperateUrl());

        SysUser sysUser = sysUserMapper.selectUserByUserName(operationRecord.getUserName());
        JSONObject res = TraceWebaseHttpUrl.writeContract(sysUser.getChainAccount(), "createOperation", funcParams);
        if (res == null) {
            log.info("createOperation发布失败：发布信息上链失败");
            return false;
        }
        return true;
    }
}
