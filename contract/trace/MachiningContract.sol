// SPDX-License-Identifier: MIT
pragma solidity ^0.6.1;

// 启用实验性的 ABIEncoderV2 以支持返回结构体类型
pragma experimental ABIEncoderV2;

// 定义合约
contract MachiningContract {
    // 定义结构体
    struct CheckInfo {
        string machingId;
        string createTime;
        string nickName;
        string phoneNumber;
        string deptName;
        string wormId;
        string testingResult;
        string inFactoryTime;
        string outFactoryTime;
        string testingPhotoUrl;
        string remarks;
    }

    // 存储所有 CheckInfo 的映射，以 wormId 为键
    mapping(string => CheckInfo) private checkInfos;

    // 事件，用于记录新的检查信息被创建
    event CheckInfoCreated(
        string machingId,
        string createTime,
        string nickName,
        string phoneNumber,
        string deptName,
        string wormId,
        string testingResult,
        string inFactoryTime,
        string outFactoryTime,
        string testingPhotoUrl,
        string remarks
    );

    // 根据 wormId 查询检查信息
    function queryCheckInfoById(
        string memory _id
    ) public view returns (CheckInfo memory) {
        return checkInfos[_id];
    }

    // 添加检查信息
    function createCheckInfo(
        string memory _machingId,
        string memory _createTime,
        string memory _nickName,
        string memory _phoneNumber,
        string memory _deptName,
        string memory _wormId,
        string memory _testingResult,
        string memory _inFactoryTime,
        string memory _outFactoryTime,
        string memory _testingPhotoUrl,
        string memory _remarks
    ) public {
        checkInfos[_wormId] = CheckInfo(
            _machingId,
            _createTime,
            _nickName,
            _phoneNumber,
            _deptName,
            _wormId,
            _testingResult,
            _inFactoryTime,
            _outFactoryTime,
            _testingPhotoUrl,
            _remarks
        );

        emit CheckInfoCreated(
            _machingId,
            _createTime,
            _nickName,
            _phoneNumber,
            _deptName,
            _wormId,
            _testingResult,
            _inFactoryTime,
            _outFactoryTime,
            _testingPhotoUrl,
            _remarks
        );
    }
}
