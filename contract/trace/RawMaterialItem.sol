// SPDX-License-Identifier: MIT
pragma solidity ^0.6.1;

// 启用实验性的 ABIEncoderV2 以支持返回结构体类型
pragma experimental ABIEncoderV2;

// 子合约：原料准备
contract RawMaterialItem {
    
    string public productId;     // 关联的商品ID
    string public stepName;      // 步骤（织造）
    string public batchNumber;   // 生产批次号
    string public materialType;  // 原料类型
    string public materialSource;// 原料来源
    string public quality;       // 质量等级
    string public result;        // 检验结果
    string public status;        // 状态（如"采购中"/"已出库"）
    string public purchaseTime;  // 采购时间

    // 构造函数：初始化原料步骤
    constructor(
        string memory _productId,
        string memory _stepName,
        string memory _batchNumber,
        string memory _materialType,
        string memory _materialSource,
        string memory _quality,
        string memory _result,
        string memory _purchaseTime
    ) public {
        productId = _productId;
        stepName = _stepName;
        batchNumber = _batchNumber;
        materialType = _materialType;
        materialSource = _materialSource;
        quality = _quality;
        result = _result;
        status = "采购中";
        purchaseTime = _purchaseTime;
    }

    // 仅加工方更新状态
    function updateStatus(string memory newStatus,string memory newPurchaseTime) external {
        status = newStatus;
        purchaseTime = newPurchaseTime;
    }
    
    // 查询织造详细
    function getRawMaterialDetails(string memory _productId) external view returns (
        string memory,string memory,string memory,string memory,string memory,string memory,string memory,string memory,string memory
    ) {
        return (productId,stepName,batchNumber,materialType,materialSource,quality,result,status,purchaseTime);
    }
}