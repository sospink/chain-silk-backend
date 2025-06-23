// SPDX-License-Identifier: MIT
pragma solidity ^0.6.1;

// 启用实验性的 ABIEncoderV2 以支持返回结构体类型
pragma experimental ABIEncoderV2;

// 定义 ProductionInfoContract 合约
contract ProductionInfoContract {
    // 定义 ProductionInfo 结构体
    struct ProductionInfo {
        string id;
        string createTime;
        string wormId;
        string productName;
        string ingredient;
        string qualityLevel;
        string size;
        string applicableScene;
        string productionWorkshop;
        string productionHours;
        string productPhotoUrl;
    }
    // 用于存储 ProductionInfo 结构体的映射，以 wormId 为键
    mapping(string => ProductionInfo) public productionInfos;
    

    

    // 创建新的 ProductionInfo 记录的函数
    function createProductionInfo(
        string memory _id,
        string memory _create_time,
        string memory _wormId,
        string memory _productName,
        string memory _ingredient,
        string memory _qualityLevel,
        string memory _size,
        string memory _applicableScene,
        string memory _productionWorkshop,
        string memory _productionHours,
        string memory _productPhotoUrl
    ) public {
        // 创建新的 ProductionInfo 结构体实例
        ProductionInfo memory newInfo = ProductionInfo({
            id: _id,
            createTime: _create_time,
            wormId: _wormId,
            productName: _productName,
            ingredient: _ingredient,
            qualityLevel: _qualityLevel,
            size: _size,
            applicableScene: _applicableScene,
            productionWorkshop: _productionWorkshop,
            productionHours: _productionHours,
            productPhotoUrl: _productPhotoUrl
        });

        // 将新记录存储到映射中
        productionInfos[_wormId] = newInfo;
    }

    // 根据 _wormId 查询 ProductionInfo 记录的函数
    function queryProductInfoByWormId(
        string memory _wormId
    ) public view returns (ProductionInfo memory) {
        // 获取对应的 ProductionInfo 记录
        return productionInfos[_wormId];
    }
    
    
    
}
