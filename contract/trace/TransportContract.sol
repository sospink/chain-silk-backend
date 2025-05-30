// SPDX-License-Identifier: MIT
pragma solidity ^0.6.1;

// 启用实验性的 ABIEncoderV2 以支持返回结构体类型
pragma experimental ABIEncoderV2;

contract TransportContract {
    // 定义结构体来存储运输信息
    struct TransportInfo {
        string id;
        string name;
        string nick_name;
        string phone_number;
        string dept_name;
        string transport_date;
        string tip_info;
        string worm_id;
        string tag;
    }

    // 存储运输信息的映射，键为运输信息的 id
    mapping(string => TransportInfo) public transportInfos;
    // 以 worm_id 为键，存储对应的运输id数组
    mapping(string => string[]) public wormIdToTransIds;

    // 根据 id 查询运输信息
    function queryTransportById(
        string memory _id
    ) public view returns (TransportInfo memory) {
        return transportInfos[_id];
    }

    function queryTransportByCropsId(
        string memory _worm_id
    ) public view returns (TransportInfo[] memory) {
        string[] memory transIds = wormIdToTransIds[_worm_id];
        TransportInfo[] memory result = new TransportInfo[](transIds.length);
        for (uint256 i = 0; i < transIds.length; i++) {
            result[i] = transportInfos[transIds[i]];
        }
        return result;
    }

    // 添加运输信息
    function createTransport(
        string memory _id,
        string memory _name,
        string memory _nick_name,
        string memory _phone_number,
        string memory _dept_name,
        string memory _transport_date,
        string memory _tip_info,
        string memory _worm_id,
        string memory _tag
    ) public {
        TransportInfo memory newTransport = TransportInfo({
            id: _id,
            name: _name,
            nick_name: _nick_name,
            phone_number: _phone_number,
            dept_name: _dept_name,
            transport_date: _transport_date,
            tip_info: _tip_info,
            worm_id: _worm_id,
            tag: _tag
        });
        transportInfos[_id] = newTransport;
        // 将 growth_id 添加到对应的 worm_id 数组中
        wormIdToTransIds[_worm_id].push(_id);
    }
}
