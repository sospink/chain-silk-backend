// SPDX-License-Identifier: MIT
pragma solidity ^0.6.1;

// 启用实验性的 ABIEncoderV2 以支持返回结构体类型
pragma experimental ABIEncoderV2;

// 子合约2：印染步骤（结构与织造一致）
contract PrintdyeingItem {
    
    string public productId;     // 关联的商品ID
    string public stepName;      // 步骤（印染）
    string public color;         // 印染颜色
    string public printPattern;  // 印染图案
    string public description;   // 印染过程详细
    string public producerName;  // 加工厂商
    string public status;        // 状态（如"未开始"/"完成"）
    string public printDyeingTime;   // 织造时间

    // 构造函数：初始化织造步骤
    constructor(
        string memory _productId,
        string memory _stepName,
        string memory _color,
        string memory _printPattern,
        string memory _description,
        string memory _producerName,
        string memory _printDyeingTime
    ) public {
        productId = _productId;
        stepName = _stepName;
        color = _color;
        printPattern = _printPattern;
        description = _description;
        producerName = _producerName;
        status = "开始中";
        printDyeingTime = _printDyeingTime;
    }

    // 仅加工方更新状态
    function updateStatus(string memory newStatus,string memory newPrintDyeingTime) external {
        status = newStatus;
        printDyeingTime = newPrintDyeingTime;
    }
    
    // 查询织造详细
    function getPrintDyeingDetails(string memory _productId) external view returns (
        string memory,string memory,string memory,string memory,string memory,string memory,string memory,string memory
    ) {
        return (productId,stepName,color,printPattern,description,producerName,status,printDyeingTime);
    }
}