package com.fisco.traces.utils;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.fisco.traces.domain.silk.*;

import java.util.ArrayList;
import java.util.List;

public class TraceDataConverter {

    public static Worm convertToWorm(String param) {
        if (param == null) {
            return null;
        }
        JSONArray data = JSON.parseArray(param);
        Worm worm = new Worm();
        worm.setWormId(data.get(0).toString());
        worm.setCreateTime(data.get(1).toString());
        worm.setWormName(data.get(2).toString());
        worm.setWormType(data.get(3).toString());
        worm.setFarmingPlace(data.get(4).toString());
        worm.setFarmerId(data.get(5).toString());
        worm.setFeedType(data.get(6).toString());
        worm.setStartDate(data.get(7).toString());
        worm.setHatchingPeriod(data.get(8).toString());
        worm.setMoltingPeriod(data.get(9).toString());
        worm.setHarvestDate(data.get(10).toString());
        return worm;
    }

    public static List<WormGrowth> convertToWormGrowthList(String param) {
        if (param == null || JSON.parseArray(param).size() < 1) {
            return null;
        }
        JSONArray array = JSON.parseArray(param);
        List<WormGrowth> wormGrowthList = new ArrayList<>();
        for (int i = 0; i < array.size(); i++) {
            String dataString = array.get(i).toString();
            JSONArray data = JSON.parseArray(dataString);
            WormGrowth wormGrowth = new WormGrowth();
            wormGrowth.setWormId(data.get(0).toString());
            wormGrowth.setCreateTime(data.get(1).toString());
            wormGrowth.setGrowthId(data.get(2).toString());
            wormGrowth.setTemperature(data.get(3).toString());
            wormGrowth.setHumidness(data.get(4).toString());
            wormGrowth.setIllumination(data.get(5).toString());
            wormGrowth.setGrowthStage(data.get(6).toString());
            wormGrowth.setPicturePath(data.get(7).toString());
            wormGrowth.setNotes(data.get(8).toString());
            wormGrowthList.add(wormGrowth);
        }
        return wormGrowthList;
    }

    public static MachingCheckInfo convertToMachingCheckInfo(String param) {
        if (param == null) {
            return null;
        }
        JSONArray data = JSON.parseArray(param);
        MachingCheckInfo machingCheckInfo = new MachingCheckInfo();
        machingCheckInfo.setId(data.get(0).toString());
        machingCheckInfo.setCreateTime(data.get(1).toString());
        machingCheckInfo.setNickName(data.get(2).toString());
        machingCheckInfo.setPhoneNumber(data.get(3).toString());
        machingCheckInfo.setDeptName(data.get(4).toString());
        machingCheckInfo.setCropsId(data.get(5).toString());
        machingCheckInfo.setTestingResult(data.get(6).toString());
        machingCheckInfo.setInFactoryTime(data.get(7).toString());
        machingCheckInfo.setOutFactoryTime(data.get(8).toString());
        machingCheckInfo.setTestingPhotoUrl(data.get(9).toString());
        machingCheckInfo.setRemarks(data.get(10).toString());
        return machingCheckInfo;
    }

    public static ProductionInfo convertToProductionInfo(String param) {
        if (param == null) {
            return null;
        }
        JSONArray data = JSON.parseArray(param);
        ProductionInfo productionInfo = new ProductionInfo();
        productionInfo.setId(data.get(0).toString());
        productionInfo.setCreateTime(data.get(1).toString());
        productionInfo.setCropsId(data.get(2).toString());
        productionInfo.setProductName(data.get(3).toString());
        productionInfo.setIngredient(data.get(4).toString());
        productionInfo.setQualityLevel(data.get(5).toString());
        productionInfo.setSize(data.get(6).toString());
        productionInfo.setApplicableScene(data.get(7).toString());
        productionInfo.setProductionWorkshop(data.get(8).toString());
        productionInfo.setProductionHours(data.get(9).toString());
        productionInfo.setProductPhotoUrl(data.get(10).toString());
        return productionInfo;
    }

    public static List<OperationRecord> convertToOperationRecordList(String param) {
        if (param == null || JSON.parseArray(param).size() < 1) {
            return null;
        }
        JSONArray array = JSON.parseArray(param);
        List<OperationRecord> operationRecordList = new ArrayList<>();
        for (int i = 0; i < array.size(); i++) {
            String dataString = array.get(i).toString();
            JSONArray data = JSON.parseArray(dataString);
            OperationRecord operationRecord = new OperationRecord();
            operationRecord.setId(data.get(0).toString());
            operationRecord.setCropsId(data.get(1).toString());
            operationRecord.setNickName(data.get(2).toString());
            operationRecord.setPhoneNumber(data.get(3).toString());
            operationRecord.setOperationDate(data.get(4).toString());
            operationRecord.setWorkContent(data.get(5).toString());
            operationRecord.setRemarks(data.get(6).toString());
            operationRecord.setOperateUrl(data.get(7).toString());
            operationRecordList.add(operationRecord);
        }
        return operationRecordList;

    }

    public static RetailerReceiveInfo convertToRetailerReceiveInfo(String param) {
        if (param == null) {
            return null;
        }
        JSONArray data = JSON.parseArray(param);
        RetailerReceiveInfo retailerReceiveInfo = new RetailerReceiveInfo();
        retailerReceiveInfo.setTraceId(data.get(0).toString());
        retailerReceiveInfo.setCreateTime(data.get(1).toString());
        retailerReceiveInfo.setCropsId(data.get(2).toString());
        retailerReceiveInfo.setNickName(data.get(3).toString());
        retailerReceiveInfo.setName(data.get(4).toString());
        retailerReceiveInfo.setPhone(data.get(5).toString());
        retailerReceiveInfo.setDeptName(data.get(6).toString());
        return retailerReceiveInfo;
    }

}
