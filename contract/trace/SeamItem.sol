// SPDX-License-Identifier: MIT
pragma solidity ^0.6.1;

// 启用实验性的 ABIEncoderV2 以支持返回结构体类型
pragma experimental ABIEncoderV2;

// 子合约3：缝制步骤（结构与织造一致）
contract SeamItem {
    string public productId;     // 关联的商品ID
    string public stepName;      // 步骤（缝制）
    string public sizeSpec;      // 尺寸规格（如"M码"）
    string public description;   // 缝制过程详细
    string public producerName;  // 加工厂商
    string public status;        // 状态（如"未开始"/"完成"）
    string public seamTime;   // 织造时间

    // 构造函数：初始化织造步骤
    constructor(
        string memory _productId,
        string memory _stepName,
        string memory _sizeSpec,
        string memory _description,
        string memory _producerName,
        string memory _seamTime
    ) public {
        productId = _productId;
        stepName = _stepName;
        sizeSpec = _sizeSpec;
        description = _description;
        producerName = _producerName;
        status = "开始中";
        seamTime = _seamTime;
    }

    // 仅加工方更新状态
    function updateStatus(string memory newStatus,string memory newSeamTime) external {
        status = newStatus;
        seamTime = newSeamTime;
    }
    
    // 查询织造详细
    function getSeamDetails(string memory _productId) external view returns (
        string memory,string memory,string memory,string memory,string memory,string memory,string memory
    ) {
        return (productId,stepName,sizeSpec,description,producerName,status,seamTime);
    }
}