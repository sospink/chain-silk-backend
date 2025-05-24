// SPDX-License-Identifier: MIT
pragma solidity ^0.6.1;

// 启用实验性的 ABIEncoderV2 以支持返回结构体类型
pragma experimental ABIEncoderV2;

// 智能合约
contract OperationRecordContract {
    // 定义操作记录结构体
    struct OperationRecord {
        string operationId;
        string cropsId;
        string nickName;
        string phoneNumber;
        string operationDate;
        string workContent;
        string remarks;
        string operateUrl;
    }
    // 操作记录映射，以 id 为键
    mapping(string => OperationRecord) public operationRecords;
    // 以 worm_id 为键，存储对应的 operationId 数组
    mapping(string => string[]) public wormIdToOperationIds;

    // 根据 worm_id 查询对应的 Operation 信息
    function queryOperationByCropsId(
        string memory _cropsId
    ) public view returns (OperationRecord[] memory) {
        string[] memory operationIds = wormIdToOperationIds[_cropsId];
        OperationRecord[] memory result = new OperationRecord[](
            operationIds.length
        );
        for (uint256 i = 0; i < operationIds.length; i++) {
            result[i] = operationRecords[operationIds[i]];
        }
        return result;
    }

    // 创建操作记录，对应 Go 中的 createOperation 函数
    function createOperation(
        string memory _operationId,
        string memory _cropsId,
        string memory _nickName,
        string memory _phoneNumber,
        string memory _operationDate,
        string memory _workContent,
        string memory _remarks,
        string memory _operateUrl
    ) public {
        operationRecords[_operationId] = OperationRecord(
            _operationId,
            _cropsId,
            _nickName,
            _phoneNumber,
            _operationDate,
            _workContent,
            _remarks,
            _operateUrl
        );
        // 将 _operationId 添加到对应的 _cropsId 数组中
        wormIdToOperationIds[_cropsId].push(_operationId);
    }
}
