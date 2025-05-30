// SPDX-License-Identifier: MIT
pragma solidity ^0.6.1;

// 启用实验性的 ABIEncoderV2 以支持返回结构体类型
pragma experimental ABIEncoderV2;

contract RetailerReceiveContract {
    // 定义结构体
    struct RetailerReceiveInfo {
        string traceId;
        string createTime;
        string wormId;
        string nickName;
        string name;
        string phone;
        string deptName;
    }
    // 存储RetailerReceiveInfo结构体的映射，以wormId作为键
    mapping(string => RetailerReceiveInfo) private retailerReceiveInfos;

    // 根据_traceId查询RetailerReceiveInfo信息
    function queryRetailerByTraceId(
        string memory _traceId
    ) public view returns (RetailerReceiveInfo memory) {
        return retailerReceiveInfos[_traceId];
    }

    // 添加商品签收信息
    function createRetailer(
        string memory _traceId,
        string memory _createTime,
        string memory _wormId,
        string memory _nickName,
        string memory _name,
        string memory _phone,
        string memory _deptName
    ) public {
        retailerReceiveInfos[_traceId] = RetailerReceiveInfo(
            _traceId,
            _createTime,
            _wormId,
            _nickName,
            _name,
            _phone,
            _deptName
        );
    }
}
