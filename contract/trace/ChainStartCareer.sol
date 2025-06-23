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

import "./OrderContract.sol";
import "./RawMaterialItem.sol";
import "./WeavingItem.sol";
import "./PrintdyeingItem.sol";
import "./SeamItem.sol";
import "./PackagItem.sol";

// 导入权限合约
contract ChainStartCareer {
    // 定义各个子合约的实例
    FarmerContract private farmerContract;
    MachiningContract private machiningContract;
    TransportContract private transportContract;
    ProductionInfoContract private productionInfoContract;
    OperationRecordContract private operationRecordContract;
    RetailerReceiveContract private retailerReceiveContract;
    
    // 订单合约地址
    mapping(string => address) public OrderAddressMap;
    // 原料合约地址
    mapping(string => address) public RawMaterialAddressMap;
    
    // 织造合约地址
    mapping(string => address) public WeavingAddressMap;
    // 印染合约地址
    mapping(string => address) public PrintdyeingAddressMap;
    // 缝制合约地址
    mapping(string => address) public SeamAddressMap;
    // 包装合约地址
    mapping(string => address) public PackageAddressMap;
    
    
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
        transportContract.createTransport(_id, _name, _nick_name, _phone_number, _dept_name, _transport_date, _tip_info, _worm_id, _tag);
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
        
        RetailerReceiveContract.RetailerReceiveInfo
            memory retailerInfo = retailerReceiveContract
                .queryRetailerByTraceId(_traceId);
	    string memory wormId = _traceId;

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
    
    // 创建订单
    function createOrder(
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
        OrderContract order = new OrderContract(_orderId,_color,_size,_productName,_material,_craft,_createTime,_price,_patternHash,_quantity);
        OrderAddressMap[_orderId] = address(order);
    }
    
    // 查询订单的合约地址
    function queryOrderContractAddress(string memory _orderId) public view returns (address) {
        return OrderAddressMap[_orderId];
    }
    
    // 查询订单的详细
    function getOrderDetails(string memory _orderId) public view returns (
        string memory, string memory, string memory,string memory, string memory, 
        string memory, string memory, string memory,string memory,
        uint256
    ) {
        OrderContract order = OrderContract(OrderAddressMap[_orderId]);
        return order.getOrderDetails();
    }
    
    // 织造
    function createWeaving(
        string memory _productId,
        string memory _stepName,
        string memory _yarnType,
        string memory _description,
        string memory _producerName,
        string memory _weavingTime
    ) public {
        WeavingItem Weaving = new WeavingItem(_productId,_stepName,_yarnType,_description,_producerName,_weavingTime);
        WeavingAddressMap[_productId] = address(Weaving);
    }

    // 查询织造详细
    function getWeavingDetails(string memory _productId) public view returns (
        string memory,string memory,string memory,string memory,string memory,string memory,string memory
    ) {
        WeavingItem Weaving = WeavingItem(WeavingAddressMap[_productId]);
        return Weaving.getWeavingDetails(_productId);
    }
    
    
    // 印染
    function createPrintdyeing (
        string memory _productId,
        string memory _stepName,
        string memory _color,
        string memory _printPattern,
        string memory _description,
        string memory _producerName,
        string memory _printDyeingTime
    ) public {
        PrintdyeingItem Printdyeing = new PrintdyeingItem(_productId,_stepName,_color,_printPattern,_description,_producerName,_printDyeingTime);
        PrintdyeingAddressMap[_productId] = address(Printdyeing);
    }
    
    // 查询印染详细
    function getPrintDyeingDetails(string memory _productId) external view returns (
        string memory,string memory,string memory,string memory,string memory,string memory,string memory,string memory
    ) {
        PrintdyeingItem Printdyeing = PrintdyeingItem(PrintdyeingAddressMap[_productId]);
        return Printdyeing.getPrintDyeingDetails(_productId);
    }
    
    
    // 缝制
    function createSeam(
        string memory _productId,
        string memory _stepName,
        string memory _sizeSpec,
        string memory _description,
        string memory _producerName,
        string memory _seamTime
    ) public {
        SeamItem Seam = new SeamItem(_productId,_stepName,_sizeSpec,_description,_producerName,_seamTime);
        SeamAddressMap[_productId] = address(Seam);
    }

    // 查询织造详细
    function getSeamDetails(string memory _productId) external view returns (
        string memory,string memory,string memory,string memory,string memory,string memory,string memory
    ) {
        SeamItem Seam =  SeamItem(SeamAddressMap[_productId]);
        return Seam.getSeamDetails(_productId);
    }   
    
    
    // 包装
    function createPackag(
        string memory _productId,
        string memory _stepName,
        string memory _packageMaterial,
        string memory _logisticsCode,
        string memory _description,
        string memory _producerName,
        string memory _packagTime
    ) public {
        PackagItem Packag = new PackagItem(_productId,_stepName,_packageMaterial,_logisticsCode,_description,_producerName,_packagTime);
        PackageAddressMap[_productId] = address(Packag);
    }
    
    // 查询织造详细
    function getPackagDetails(string memory _productId) external view returns (
        string memory,string memory,string memory,string memory,string memory,string memory,string memory,string memory
    ) {
        PackagItem Packag = PackagItem(PackageAddressMap[_productId]);
        return Packag.getPackagDetails(_productId);
    }    
    
    
    // 查看加工的四个部分的合约地址
    function getProcessAddress(string memory _productId) public view returns(address,address,address,address,address) {
        return (RawMaterialAddressMap[_productId],WeavingAddressMap[_productId],PrintdyeingAddressMap[_productId],SeamAddressMap[_productId],PackageAddressMap[_productId]);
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
    
    
    function updateWeavingStatus(string memory _productId,string memory _newStatus,string memory _newOverTime) public {
        WeavingItem Weaving = WeavingItem(WeavingAddressMap[_productId]);
        Weaving.updateStatus(_newStatus,_newOverTime);
    }
    
    function updatePrintDyeingStatus(string memory _productId,string memory _newStatus,string memory _newOverTime) public {
        PrintdyeingItem Printdyeing = PrintdyeingItem(PrintdyeingAddressMap[_productId]);
        Printdyeing.updateStatus(_newStatus,_newOverTime);
    }
    
    function updateSeamStatus(string memory _productId,string memory _newStatus,string memory _newOverTime) public {
        SeamItem Seam =  SeamItem(SeamAddressMap[_productId]);
        Seam.updateStatus(_newStatus,_newOverTime);
    }
    
    function updatePackagStatus(string memory _productId,string memory _newStatus,string memory _newOverTime) public {
        PackagItem Packag = PackagItem(PackageAddressMap[_productId]);
        Packag.updateStatus(_newStatus,_newOverTime);
    }
    
    
    // 构造函数：初始化原料步骤
    function createRawMaterial(
        string memory _productId,
        string memory _stepName,
        string memory _batchNumber,
        string memory _materialType,
        string memory _materialSource,
        string memory _quality,
        string memory _result,
        string memory _purchaseTime
    ) public {
        RawMaterialItem RawMaterial = new RawMaterialItem(_productId,_stepName,_batchNumber,_materialType,_materialSource,_quality,_result,_purchaseTime);
        RawMaterialAddressMap[_productId] = address(RawMaterial);
    }

    // 仅加工方更新状态
    function updateRawMaterialStatus(string memory _productId,string memory newStatus,string memory newPurchaseTime) public {
        RawMaterialItem RawMaterial = RawMaterialItem(RawMaterialAddressMap[_productId]);
        RawMaterial.updateStatus(newStatus,newPurchaseTime);
    }
    
    // 查询织造详细
    function getRawMaterialDetails(string memory _productId) external view returns (
        string memory,string memory,string memory,string memory,string memory,string memory,string memory,string memory,string memory
    ) {
        RawMaterialItem RawMaterial = RawMaterialItem(RawMaterialAddressMap[_productId]);
        return RawMaterial.getRawMaterialDetails(_productId);
    }
}
