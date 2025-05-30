// SPDX-License-Identifier: MIT
pragma solidity ^0.6.1;

// 启用实验性的 ABIEncoderV2 以支持返回结构体类型
pragma experimental ABIEncoderV2;

//主合约
// 引入各个子合约
import "./FarmerContract.sol";
import "./MachiningContract.sol";
import "./TransportContract.sol";
import "./ProductionInfoContract.sol";
import "./OperationRecordContract.sol";
import "./RetailerReceiveContract.sol";

// 导入权限合约
contract ChainStartCareer {
    // 定义各个子合约的实例
    FarmerContract private farmerContract;
    MachiningContract private machiningContract;
    TransportContract private transportContract;
    ProductionInfoContract private productionInfoContract;
    OperationRecordContract private operationRecordContract;
    RetailerReceiveContract private retailerReceiveContract;

    constructor() public {
        farmerContract = new FarmerContract();
        machiningContract = new MachiningContract();
        transportContract = new TransportContract();
        productionInfoContract = new ProductionInfoContract();
        operationRecordContract = new OperationRecordContract();
        retailerReceiveContract = new RetailerReceiveContract();
    }

    // 创建养蚕信息
    function createWorm(
        string memory _worm_id,
        string memory _create_time,
        string memory _worm_name,
        string memory _worm_type,
        string memory _farming_place,
        string memory _farmer_id,
        string memory _feed_type,
        string memory _start_date,
        string memory _hatching_period,
        string memory _molting_period,
        string memory _harvest_date
    ) public {
        farmerContract.createWorm(
            _worm_id,
            _create_time,
            _worm_name,
            _worm_type,
            _farming_place,
            _farmer_id,
            _feed_type,
            _start_date,
            _hatching_period,
            _molting_period,
            _harvest_date
        );
    }

    // 记录蚕生长信息
    function recordWormGrowth(
        string memory _worm_id,
        string memory _create_time,
        string memory _growth_id,
        string memory _temperature,
        string memory _humidness,
        string memory _illumination,
        string memory _growth_stage,
        string memory _picture_path,
        string memory _notes
    ) public {
        farmerContract.recordWormGrowth(
            _worm_id,
            _create_time,
            _growth_id,
            _temperature,
            _humidness,
            _illumination,
            _growth_stage,
            _picture_path,
            _notes
        );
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
        transportContract.createTransport(
            _id,
            _name,
            _nick_name,
            _phone_number,
            _dept_name,
            _transport_date,
            _tip_info,
            _worm_id,
            _tag
        );
    }

    // 添加原料质检信息
    function createMaching(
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
        machiningContract.createCheckInfo(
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

    // 创建商品记录的函数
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
        productionInfoContract.createProductionInfo(
            _id,
            _create_time,
            _wormId,
            _productName,
            _ingredient,
            _qualityLevel,
            _size,
            _applicableScene,
            _productionWorkshop,
            _productionHours,
            _productPhotoUrl
        );
    }

    // 创建商品加工操作记录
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
        operationRecordContract.createOperation(
            _operationId,
            _cropsId,
            _nickName,
            _phoneNumber,
            _operationDate,
            _workContent,
            _remarks,
            _operateUrl
        );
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
        retailerReceiveContract.createRetailer(
            _traceId,
            _createTime,
            _wormId,
            _nickName,
            _name,
            _phone,
            _deptName
        );
    }
    // 根据 worm_id 查询养蚕信息
    function getWorm(string memory _worm_id) public view returns (FarmerContract.Worm memory) {
        return farmerContract.getWorm(_worm_id);
    }

    // 根据 worm_id 查询对应的 WormGrowth 信息
    function queryProcessByWormId(
        string memory _worm_id
    ) public view returns (FarmerContract.WormGrowth[] memory) {
        return farmerContract.queryProcessByWormId(_worm_id);
    }

    function queryTransportByCropsId(
        string memory _worm_id
    ) public view returns (TransportContract.TransportInfo[] memory) {
        return transportContract.queryTransportByCropsId(_worm_id);
    }

    // 根据 wormId 查询原料质检信息
    function queryCheckInfoById(
        string memory _id
    ) public view returns (MachiningContract.CheckInfo memory) {
        return machiningContract.queryCheckInfoById(_id);
    }

    // 根据 _wormId 查询商品记录
    function queryProductInfoByWormId(
        string memory _wormId
    ) public view returns (ProductionInfoContract.ProductionInfo memory) {
        return productionInfoContract.queryProductInfoByWormId(_wormId);
    }

    // 根据 worm_id 查询对应的 Operation 信息
    function queryOperationByCropsId(
        string memory _cropsId
    ) public view returns (OperationRecordContract.OperationRecord[] memory) {
        return operationRecordContract.queryOperationByCropsId(_cropsId);
    }

    // 根据_wormId查询RetailerReceiveInfo信息
    function queryRetailerByTraceId(
        string memory _traceId
    ) public view returns (RetailerReceiveContract.RetailerReceiveInfo memory) {
        return retailerReceiveContract.queryRetailerByTraceId(_traceId);
    }

    // 根据traceId查询养殖信息、生长信息、加工信息、接收信息
    function queryAllInfoByTraceId(
        string memory _traceId
    )
        public
        view
        returns (
            FarmerContract.Worm memory,
            FarmerContract.WormGrowth[] memory,
            MachiningContract.CheckInfo memory,
            ProductionInfoContract.ProductionInfo memory,
            OperationRecordContract.OperationRecord[] memory,
            RetailerReceiveContract.RetailerReceiveInfo memory
        )
    {
        // 根据traceId获取RetailerReceiveInfo信息

        RetailerReceiveContract.RetailerReceiveInfo
            memory retailerInfo = retailerReceiveContract
                .queryRetailerByTraceId(_traceId);
        string memory wormId = retailerInfo.wormId;

        // 根据wormId获取养殖信息
        FarmerContract.Worm memory wormInfo = farmerContract.getWorm(wormId);

        // 根据wormId获取生长信息
        FarmerContract.WormGrowth[] memory wormGrowthInfos = farmerContract
            .queryProcessByWormId(wormId);

        // 根据wormId获取原料质检信息
        MachiningContract.CheckInfo memory machiningInfo = machiningContract
            .queryCheckInfoById(wormId);

        ProductionInfoContract.ProductionInfo memory productionInfo = productionInfoContract
            .queryProductInfoByWormId(wormId);    

        // 根据wormId获取加工信息
        OperationRecordContract.OperationRecord[]
            memory operationInfos = operationRecordContract
                .queryOperationByCropsId(wormId);

        return (
            wormInfo,
            wormGrowthInfos,
            machiningInfo,
            productionInfo,
            operationInfos,
            retailerInfo
        );
    }

    // 比较两个字符串是否相等
    function compareStrings(
        string memory _a,
        string memory _b
    ) public pure returns (bool) {
        // 使用 keccak256 进行哈希处理并比较哈希值
        return
            keccak256(abi.encodePacked(_a)) == keccak256(abi.encodePacked(_b));
    }
}
