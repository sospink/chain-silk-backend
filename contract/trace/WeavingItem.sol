// SPDX-License-Identifier: MIT
pragma solidity ^0.6.1;

// 启用实验性的 ABIEncoderV2 以支持返回结构体类型
pragma experimental ABIEncoderV2;

// 子合约1：织造步骤
contract WeavingItem {
    
    string public productId;     // 关联的商品ID
    string public stepName;      // 步骤（织造）
    string public yarnType;      // 织造类型
    string public description;   // 织造过程详细
    string public producerName;  // 加工厂商
    string public status;        // 状态（如"未开始"/"完成"）
    string public weavingTime;   // 织造时间

    // 构造函数：初始化织造步骤
    constructor(
        string memory _productId,
        string memory _stepName,
        string memory _yarnType,
        string memory _description,
        string memory _producerName,
        string memory _weavingTime
    ) public {
        productId = _productId;
        stepName = _stepName;
        yarnType = _yarnType;
        description = _description;
        producerName = _producerName;
        status = "开始中";
        weavingTime = _weavingTime;
    }

    // 仅加工方更新状态
    function updateStatus(string memory newStatus,string memory newWeavingTime) external {
        status = newStatus;
        weavingTime = newWeavingTime;
    }
    
    // 查询织造详细
    function getWeavingDetails(string memory _productId) external view returns (
        string memory,string memory,string memory,string memory,string memory,string memory,string memory
    ) {
        return (productId,stepName,yarnType,description,producerName,status,weavingTime);
    }
}