// SPDX-License-Identifier: MIT
pragma solidity ^0.6.1;

// 启用实验性的 ABIEncoderV2 以支持返回结构体类型
pragma experimental ABIEncoderV2;

contract OrderContract {

    // 订单核心字段（全局变量）
    string public orderId;          // 订单ID
    string public color;            // 颜色
    string public size;             // 尺寸
    string public productName;      // 产品名称
    string public material;         // 材质
    string public craft;            // 工艺
    string public createTime;       // 创建时间戳
    string public price;            // 价格
    string public patternHash;      // 图案哈希（如IPFS CID）
    uint256 public quantity;        // 数量
    
    // 构造函数：初始化订单数据
    constructor(
        string memory _orderId,
        string memory _color,
        string memory _size,
        string memory _productName,
        string memory _material,
        string memory _craft,
        string memory _createTime,
        string memory _price,
        string memory _patternHash,
        uint256 _quantity
    ) public {
        // 初始化字段
        orderId = _orderId;
        color = _color;
        size = _size;
        productName = _productName;
        material = _material;
        craft = _craft;
        createTime = _createTime;
        price = _price;
        patternHash = _patternHash;
        quantity = _quantity;
    }
    
     // 查看订单详情
    function getOrderDetails() external view returns (
        string memory, string memory, string memory,string memory, string memory, 
        string memory, string memory, string memory,string memory,
        uint256
    ) {
        return (
            orderId, color, size, productName, material,craft,
            createTime, price, patternHash, quantity
        );
    }
}