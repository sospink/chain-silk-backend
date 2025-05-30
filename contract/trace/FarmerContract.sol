// SPDX-License-Identifier: MIT
pragma solidity ^0.6.1;

// 启用实验性的 ABIEncoderV2 以支持返回结构体类型
pragma experimental ABIEncoderV2;

// 记录养蚕的相关信息
contract FarmerContract {
    // 养蚕信息结构体
    struct Worm {
        string worm_id; // 蚕批次 ID
        string create_time; //登记时间
        string worm_name; //名称
        string worm_type; // 蚕种类型
        string farming_place; // 养殖地
        string farmer_id; // 养蚕农户ID
        string feed_type; // 饲料类型
        string start_date; // 养殖开始日期
        string hatching_period; // 孵化周期
        string molting_period; // 蜕皮周期
        string harvest_date; // 蚕茧收获日期
    }

    // 记录蚕生长过程中的数据，例如湿度、温度、生长阶段、图片记录等
    struct WormGrowth {
        string worm_id; // 蚕批次 ID
        string create_time; //登记时间
        string growth_id; // 生长记录 ID，主键
        string temperature; // 温度
        string humidness; // 湿度
        string illumination; // 光照强度
        string growth_stage; // 生长阶段
        string picture_path; // 图片路径
        string notes;
    }

    // 存储养蚕信息的映射，key 为 worm_id
    mapping(string => Worm) public worms;
    // 存储蚕生长过程信息的映射，key 为 growth_id
    mapping(string => WormGrowth) public wormGrowths;
    // 以 worm_id 为键，存储对应的 growth_id 数组
    mapping(string => string[]) public wormIdToGrowthIds;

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
        worms[_worm_id] = Worm(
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
        wormGrowths[_growth_id] = WormGrowth(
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
        // 将 growth_id 添加到对应的 worm_id 数组中
        wormIdToGrowthIds[_worm_id].push(_growth_id);
    }

    // 根据 worm_id 查询养蚕信息
    function getWorm(string memory _worm_id) public view returns (Worm memory) {
        return worms[_worm_id];
    }

    // 根据 growth_id 查询蚕生长信息
    function getWormGrowth(
        string memory _growth_id
    ) public view returns (WormGrowth memory) {
        return wormGrowths[_growth_id];
    }

    // 根据 worm_id 查询对应的 WormGrowth 信息
    function queryProcessByWormId(
        string memory _worm_id
    ) public view returns (WormGrowth[] memory) {
        string[] memory growthIds = wormIdToGrowthIds[_worm_id];
        WormGrowth[] memory result = new WormGrowth[](growthIds.length);
        for (uint256 i = 0; i < growthIds.length; i++) {
            result[i] = wormGrowths[growthIds[i]];
        }

        return result;
    }
}
