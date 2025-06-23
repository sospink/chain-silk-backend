// SPDX-License-Identifier: MIT
pragma solidity ^0.6.1;

// 启用实验性的 ABIEncoderV2 以支持返回结构体类型
pragma experimental ABIEncoderV2;

// 子合约4：包装步骤（结构与织造一致）
contract PackagItem {
    string public productId;        // 关联的商品ID
    string public stepName;         // 步骤（包装）
    string public packageMaterial;  // 包装材料（如"瓦楞纸箱"）
    string public logisticsCode;    // 物流单号（如"SF123456789"）
    string public description;      // 包装过程详细
    string public producerName;     // 加工厂商
    string public status;           // 状态（如"未开始"/"完成"）
    string public packagTime;       // 织造时间

    // 构造函数：初始化织造步骤
    constructor(
        string memory _productId,
        string memory _stepName,
        string memory _packageMaterial,
        string memory _logisticsCode,
        string memory _description,
        string memory _producerName,
        string memory _packagTime
    ) public {
        productId = _productId;
        stepName = _stepName;
        packageMaterial = _packageMaterial;
        logisticsCode = _logisticsCode;
        description = _description;
        producerName = _producerName;
        status = "开始中";
        packagTime = _packagTime;
    }

    // 仅加工方更新状态
    function updateStatus(string memory newStatus,string memory newPackagTime) external {
        status = newStatus;
        packagTime = newPackagTime;
    }
    
    // 查询织造详细
    function getPackagDetails(string memory _productId) external view returns (
        string memory,string memory,string memory,string memory,string memory,string memory,string memory,string memory
    ) {
        return (productId,stepName,packageMaterial,logisticsCode,description,producerName,status,packagTime);
    }
}