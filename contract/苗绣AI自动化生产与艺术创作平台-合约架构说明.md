# 苗绣AI自动化生产与艺术创作平台：合约架构说明

> 说明对象：`chain-silk-backend/contract/nft` 与 `chain-silk-backend/contract/trace`  
> 备注：目录与合约文件名沿用旧项目命名（如 `MuralNftContract`、`ChainStartCareer`、`wormId` 等），不影响在“苗绣AI自动化生产与艺术创作平台”中的实际使用。本文以**新业务语义**进行解释与映射。

## 1. 合约总体架构（两大合约域）

平台合约分为两部分：

1) **数字藏品 NFT 合约（非遗数字化）**  
用于对苗绣图案/纹样/艺术创作进行数字化发行与管理（铸造、转移、销毁、查询元数据等）。

2) **生产加工全过程溯源合约（生产全流程上链）**  
用于记录苗绣从下单到交付的关键节点与过程数据，形成可验证、可追溯的链上凭证。

目录结构：

```text
chain-silk-backend/contract/
  nft/
    MuralNftContract.sol
    LibString.sol
    Address.sol
  trace/
    ChainStartCareer.sol
    OrderContract.sol
    RawMaterialItem.sol
    WeavingItem.sol
    PrintdyeingItem.sol
    SeamItem.sol
    PackagItem.sol
    OperationRecordContract.sol
    ProductionInfoContract.sol
    ...（旧项目的参与方/运输等合约，可选）
```

## 2. 数字藏品（NFT）合约：苗绣纹样/图案数字化

对应目录：`chain-silk-backend/contract/nft`

### 2.1 核心合约

- `MuralNftContract.sol`：当前平台用于承载“苗绣数字藏品”的 NFT 合约（名称沿用旧项目）。

### 2.2 NFT 元数据模型（链上字段）

合约内部结构体 `NFT` 维护以下字段（关键字段）：

- `tokenId`：藏品 ID（字符串）
- `series`：系列（如“传统纹样”“传承人作品”“AI 共创”等）
- `name` / `description`
- `price`：价格（数值）
- `uri`：资源地址（推荐存放 IPFS/对象存储 URL；链上仅保存 URI）
- `totalStock`：库存/发行量
- `ownerAddress`：当前所有者
- `status`：状态（`1` 铸造，`0` 销毁）

### 2.3 主要能力

- 铸造：`mint(...)`（仅合约 `owner` 可调用）
- 查询：`queryNftDetail(tokenId)`、`getTokenURI(tokenId)`、`totalSupply()`
- 转移：`transfer(from,to,tokenId)`（当前实现为仅 `owner` 可调用，偏“中心化托管式转移”）
- 销毁：`burn(ownerAddress,tokenId)`（仅 `owner` 可调用）

> 重要说明：该合约是“自定义 NFT 管理合约”，并非标准 ERC-721/1155 接口实现；如果未来需要对接通用钱包/交易市场，通常需要适配标准接口或在业务层做兼容。

## 3. 生产加工全过程溯源合约：围绕新流程的链上建模

对应目录：`chain-silk-backend/contract/trace`

### 3.1 新业务主流程（平台口径）

平台溯源以以下 6 个关键节点为主：

1. 订单  
2. 备料  
3. 打样  
4. 绣制  
5. 定型  
6. 包装  

### 3.2 链上合约落点（与现有合约的映射）

现有溯源合约中，已包含“订单 + 多个工序子合约 + 状态更新”的结构。为贴合新流程，推荐按以下方式使用：

| 新流程节点 | 推荐合约/方法 | 说明（旧命名兼容策略） |
|---|---|---|
| 订单 | `ChainStartCareer.createOrder(...)` + `OrderContract` | `OrderContract` 已包含 `patternHash`（可用于绑定图案文件哈希/IPFS CID） |
| 备料 | `ChainStartCareer.createRawMaterial(...)` + `updateRawMaterialStatus(...)` | 对应 `RawMaterialItem`；字段可直接表达原料来源、质检结果、采购时间等 |
| 打样 | `ChainStartCareer.createWeaving(...)` | 复用 `WeavingItem`，将 `stepName` 填“打样”，`yarnType/description` 用于记录底布/线材/样板说明与样稿链接（建议放入 `description`） |
| 绣制 | `ChainStartCareer.createPrintdyeing(...)` | 复用 `PrintdyeingItem`，将 `stepName` 填“绣制”，`printPattern` 可填纹样编号/图案 CID，`color` 记录配色/线色方案 |
| 定型 | `ChainStartCareer.createSeam(...)` | 复用 `SeamItem`，将 `stepName` 填“定型”，`sizeSpec` 可表达定型规格/尺寸要求，`description` 记录工艺参数与过程材料 |
| 包装 | `ChainStartCareer.createPackag(...)` | 对应 `PackagItem`，记录包装材料、物流单号、包装说明与时间 |

> 若你更希望“每个节点都能追加多条过程记录/多图多文件”，可同时使用 `OperationRecordContract.createOperation(...)` 把每个阶段拆成多条操作日志（例如打样多次迭代、绣制多段工时、定型多次返工等）。

### 3.3 主合约（聚合入口）：`ChainStartCareer.sol`

`ChainStartCareer` 作为溯源聚合合约，提供两类能力：

1) **部署/管理工序子合约地址**（以 `productId` 为 key）：  
- `OrderAddressMap[orderId] -> OrderContract 地址`  
- `RawMaterialAddressMap[productId] -> RawMaterialItem 地址`  
- `WeavingAddressMap[productId] -> WeavingItem 地址`  
- `PrintdyeingAddressMap[productId] -> PrintdyeingItem 地址`  
- `SeamAddressMap[productId] -> SeamItem 地址`  
- `PackageAddressMap[productId] -> PackagItem 地址`  
并提供 `getProcessAddress(productId)` 一次性返回所有工序合约地址。

2) **统一查询与状态更新**：  
- 订单查询：`getOrderDetails(orderId)`  
- 工序详情：`getRawMaterialDetails(...)` / `getWeavingDetails(...)` / `getPrintDyeingDetails(...)` / `getSeamDetails(...)` / `getPackagDetails(...)`  
- 工序状态更新：`updateRawMaterialStatus(...)` / `updateWeavingStatus(...)` / `updatePrintDyeingStatus(...)` / `updateSeamStatus(...)` / `updatePackagStatus(...)`

### 3.4 关键标识建议（避免旧变量名造成歧义）

为便于后端与前端统一，建议在业务层约定：

- `orderId`：订单唯一 ID（用于 `OrderAddressMap`）
- `productId`：与该订单关联的“生产批次/产品实例 ID”（用于所有工序子合约映射 key）
- `patternHash`：图案文件哈希 / IPFS CID（订单侧字段，可用于与 NFT/素材库关联）

旧项目遗留变量（如 `wormId`、`cropsId`）在新平台中建议统一解释为：**产品/批次追溯 ID（traceId/productId）**。

## 4. NFT 与溯源的业务联动（平台视角）

围绕“苗绣AI自动化生产与艺术创作平台”，推荐用以下方式打通两域：

- **创作域 → 数字藏品**：图案/纹样/AI 生成作品上链为 NFT，`uri` 指向图案资源（IPFS/OSS），`series` 标注来源与类型。
- **生产域 → 订单与图案绑定**：下单时在 `OrderContract.patternHash` 写入“本次生产使用的纹样哈希/CID”，实现“订单-图案”可验证绑定。
- **数字藏品与实物关联（可选）**：业务层可约定 `tokenId` 与 `orderId/productId` 的关联关系（例如在后端数据库维护映射，或把关联信息写入 `description`/扩展字段对应的 off-chain 元数据）。

## 5. 风险与改进建议（与新平台落地相关）

当前 `trace` 目录下多数工序合约/主合约方法为 `public/external`，且**未做角色权限控制**（注释写“仅加工方更新”，但链上未校验 `msg.sender`）。在新平台生产环境中建议至少补齐其中一种：

- 方案 A：在主合约引入 `owner/role`，只允许授权地址创建/更新工序
- 方案 B：每个工序子合约记录 `operator`，`updateStatus` 校验调用者
- 方案 C：在联盟链权限体系/网关层做强约束（但仍建议合约侧做最小校验）

另外，NFT 合约的 `transfer/burn/mint` 均由 `owner` 托管式控制，符合“平台统一发行/统一交割”模式；若未来要支持用户自助转移/市场化交易，需要调整权限与接口设计。

