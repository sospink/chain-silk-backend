// 指定 Solidity 编译器版本
pragma experimental ABIEncoderV2;
pragma solidity 0.6.10;

import "./LibString.sol";
import "./Address.sol";

contract MuralNftContract {
    
    using LibString for *;
    using Address for *; 
    
    // 定义合约的拥有者地址
    address public owner;
    
    // 已铸造的令牌总数
    uint256 private _totalSupply;

    struct NFT {
        // 艺术品ID
        string tokenId;
        // 系列
        string  series;
        // 艺术品名称
        string  name;
        // 艺术品描述
        string  description;
        // 艺术品价格
        uint256 price;
        // 艺术品资源
        string  uri;
        // 艺术品所有者
        address ownerAddress;
        // 艺术品库存
        uint256 totalStock;
        // 艺术品状态 1: 铸造  0: 销毁
        uint256 status;
    }
    
    // 从令牌ID到所有者地址的映射
    mapping(string => address) private _nftTokenIdOwner;
    
    // 从所有者地址到拥有的令牌ID列表的映射
    mapping(address => string[]) private _ownedTokens;
    
    // 令牌ID到NFT元数据的映射
    mapping(string => NFT) private _nftMap;
    
    
    
    // 铸造数字壁画NFT事件
    event Mint(
        address indexed from,
        string indexed tokenId
        );
    
    // 令牌转移事件
    event Transfer(
        address indexed from,
        address indexed to, 
        string indexed tokenId
        );

    // 当令牌被批准时发出的事件
    event Approval(
        address indexed owner,
        address indexed approved,
        uint256 indexed tokenId
        );

    // 当令牌被燃烧时发出的事件
    event Burn(
        address indexed owner, 
        string indexed tokenId
        );
    
    
    // 初始化当前合约所有者为管理员
    constructor() public {
        owner = msg.sender;
        _totalSupply = 0;
    }
    
    
    // 函数：向给定地址铸造一个新的NFT，仅限合约所有者调用
    // 增加总供应量并分配所有权，并设置元数据
    function mint(
        address to, 
        string memory tokenId,
        string memory name,
        string memory series,
        string memory description,
        uint256 price,
        string memory uri,
        uint256 totalStock
    ) public returns (string memory) {
        require(!Address.isEmptyAddress(owner),"owner is empty");
        require(msg.sender == owner, "Only contract owner can mint");

        // 铸造NFT
        NFT storage nft = _nftMap[tokenId];
        nft.tokenId = tokenId;
        nft.series = series;
        nft.name = name;
        nft.description = description;
        nft.price = price;
        nft.uri = uri;
        nft.totalStock = totalStock;
        nft.ownerAddress = to;
        nft.status = 1;
        
        // 初始化令牌ID绑定用户地址
        _nftTokenIdOwner[tokenId] = to; 
        _ownedTokens[to].push(tokenId);
        
        // 更新NFT总数
        _totalSupply += 1;
        // 触发事件
        emit Mint(to,tokenId);
        return tokenId;
    }
    
    // 函数：查询NFT元数据
    // 根据令牌ID查询NFT的元数据信息
    function queryNftDetail(string memory tokenId) public view returns(
        string memory,
        string memory,
        string memory,
        string memory,
        uint256,
        string memory,
        address,
        uint256,
        uint256
    ){
        NFT memory nft = _nftMap[tokenId];
        return (nft.tokenId,nft.series,nft.name,nft.description,nft.price,nft.uri,nft.ownerAddress,nft.totalStock,nft.status);
    }
    
    // 函数：燃烧（销毁）一个令牌，仅限所有者调用
    function burn(address ownerAddress,string memory tokenId) public {
        require(!Address.isEmptyAddress(owner),"owner is empty");
        // 禁止非合约所有者进行燃烧令牌
        require(msg.sender == owner, "Only contract owner can mint");
        // 获取所有者的token数组
        string[] storage ownerTokens = _ownedTokens[ownerAddress];
        uint256 tokenCount = ownerTokens.length;
        
        // 查找tokenId在数组中的索引
        uint256 targetIndex = tokenCount; // 初始化为无效索引
        for (uint256 i = 0; i < tokenCount; i++) {
            if (keccak256(abi.encodePacked(ownerTokens[i])) == keccak256(abi.encodePacked(tokenId))) {
                targetIndex = i;
                break;
            }
        }
        // 交换删除法：用最后一个元素覆盖目标位置，再删除最后一个元素（节省gas）
        if (targetIndex != tokenCount - 1) {
            ownerTokens[targetIndex] = ownerTokens[tokenCount - 1];
        }
        // 移除最后一个元素（原目标元素已被覆盖）
        ownerTokens.pop(); 
        
        _totalSupply-=1;
        
        // 销毁NFT
        delete _nftTokenIdOwner[tokenId];
        delete _nftMap[tokenId];
        emit Burn(ownerAddress, tokenId);
    }
    
    
    // 函数：转移令牌的所有权
    // 调用者必须是当前所有者
    function transfer(address from, address to, string memory tokenId) public {
        require(!Address.isEmptyAddress(owner),"owner is empty");
        require(msg.sender == owner, "Only owner can transfer");
        
        // 获取from所有者的token数组
        string[] storage ownerTokens = _ownedTokens[from];
        uint256 tokenCount = ownerTokens.length;
        
        // 查找tokenId在数组中的索引
        uint256 targetIndex = tokenCount; // 初始化为无效索引
        for (uint256 i = 0; i < tokenCount; i++) {
            if (keccak256(abi.encodePacked(ownerTokens[i])) == keccak256(abi.encodePacked(tokenId))) {
                targetIndex = i;
                break;
            }
        }
        // 交换删除法：用最后一个元素覆盖目标位置，再删除最后一个元素（节省gas）
        if (targetIndex != tokenCount - 1) {
            ownerTokens[targetIndex] = ownerTokens[tokenCount - 1];
        }
        // 移除最后一个元素并且更新to地址的令牌ID
        ownerTokens.pop(); 
        _ownedTokens[to].push(tokenId);

        // 更新所有者
        _nftMap[tokenId].ownerAddress = to;
        _nftTokenIdOwner[tokenId] = to;
        emit Transfer(from, to, tokenId);
    }
    
    // 函数：查看当前令牌所有者
    function getTokenIdOwner(string memory tokenId) public view returns(address){
        return _nftTokenIdOwner[tokenId];
    }
    
    // 函数：查看当前所有者的所有令牌
    function getOwnerTokens(address ownerAddress) public view returns(string[] memory){
        return _ownedTokens[ownerAddress];
    }
    
    // 函数：获取令牌的总供应量
    function totalSupply() public view returns (uint256) {
        return _totalSupply;
    }
    
    // 函数：获取令牌的URI 
    function getTokenURI(string memory tokenId) public view returns (string memory) {
        return _nftMap[tokenId].uri;
    }
    
    
}