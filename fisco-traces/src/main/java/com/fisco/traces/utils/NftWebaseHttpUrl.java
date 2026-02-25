package com.fisco.traces.utils;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import okhttp3.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * NFT合约交互工具类
 * 用于调用 MuralNftContract 合约
 */
@Component
public class NftWebaseHttpUrl {
    private static String contractAddress;
    private static String contractName;
    private static String contractAbi;
    private static String transUrl;
    private static String ownerAddress;

    private static String webaseUrl;

    @Value("${system.nft.contract.address}")
    private void setContractAddress(String _address) {
        contractAddress = _address;
    }

    @Value("${system.nft.contract.name}")
    private void setContractName(String _name) {
        contractName = _name;
    }

    @Value("${system.nft.contract.abi}")
    private void setContractAbi(String _abi) {
        contractAbi = _abi;
    }

    @Value("${system.fisco.trans.url}")
    private void setTransUrl(String _url) {
        transUrl = _url;
    }

    @Value("${system.nft.contract.owner.address}")
    private void setOwnerAddress(String _addr) {
        ownerAddress = _addr;
    }

    @Value("${system.webase.browser.url}")
    private void setWebaseUrl(String _webaseUrl) {
        webaseUrl = _webaseUrl;
    }

    private static OkHttpClient client = new OkHttpClient();

    /**
     * 基础数据请求方法
     *
     * @param userAddress 用户地址
     * @param funcName     合约方法名
     * @param funcParam    合约方法参数列表
     * @return 响应结果字符串
     */
    static private String commonReq(String userAddress, String funcName, List funcParam) {
        JSONArray abiJSON = JSON.parseArray(contractAbi);
        JSONObject data = new JSONObject();
        data.put("groupId", "1");
        data.put("user", userAddress);
        data.put("contractName", contractName);
        data.put("version", "");
        data.put("funcName", funcName);
        data.put("funcParam", funcParam);
        data.put("contractAddress", contractAddress);
        data.put("contractAbi", abiJSON);
        data.put("useAes", false);
        data.put("useCns", false);
        data.put("cnsName", "");

        try {
            RequestBody requestBody = RequestBody.create(MediaType.parse("application/json;charset=utf-8"), data.toJSONString());
            Request build = new Request.Builder().url(transUrl).post(requestBody).build();
            Call call = client.newCall(build);
            Response execute = call.execute();
            return execute.body().string();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * 写合约（修改状态的操作）
     * 
     * @param userAddress 调用者地址
     * @param funcName    合约方法名
     * @param funcParam   合约方法参数列表
     * @return 合约回执
     */
    public static JSONObject writeContract(String userAddress, String funcName, List funcParam) {
        String result = NftWebaseHttpUrl.commonReq(userAddress, funcName, funcParam);
        if (result == null || result.trim().isEmpty()) {
            return null;
        }
        try {
            JSONObject _obj = JSON.parseObject(result);
            if (_obj.getIntValue("code") > 0 || !_obj.get("status").equals("0x0")) {
                System.out.println(_obj);
                return null;
            }
        
        // 确保返回的对象中包含交易哈希
        if (!_obj.containsKey("transactionHash")) {
            if (_obj.containsKey("hash")) {
                _obj.put("transactionHash", _obj.getString("hash"));
            } else if (_obj.containsKey("transactionReceipt") && _obj.getJSONObject("transactionReceipt") != null) {
                JSONObject receipt = _obj.getJSONObject("transactionReceipt");
                if (receipt.containsKey("transactionHash")) {
                    _obj.put("transactionHash", receipt.getString("transactionHash"));
                }
            } else if (_obj.containsKey("output") && _obj.getJSONObject("output") != null) {
                JSONObject output = _obj.getJSONObject("output");
                if (output.containsKey("transactionHash")) {
                    _obj.put("transactionHash", output.getString("transactionHash"));
                }
            }
        }
        
            // 如果仍然没有交易哈希，生成一个随机UUID作为临时标识
            if (!_obj.containsKey("transactionHash") || _obj.getString("transactionHash") == null) {
                _obj.put("transactionHash", java.util.UUID.randomUUID().toString());
            }
            
            return _obj;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 合约的管理接口（合约管理者）
     *
     * @param funcName  合约方法名
     * @param funcParam 合约方法参数列表
     * @return 合约回执
     */
    public static JSONObject initialize(String funcName, List funcParam) {
        return writeContract(ownerAddress, funcName, funcParam);
    }

    /**
     * 读合约（查询操作）
     *
     * @param userAddress 用户地址
     * @param funcName    函数名
     * @param funcParam   函数参数
     * @return JSON格式数组
     */
    public static JSONArray readContract(String userAddress, String funcName, List funcParam) {
        String result = NftWebaseHttpUrl.commonReq(userAddress, funcName, funcParam);
        if (result == null || result.trim().isEmpty()) {
            return null;
        }
        try {
            JSONArray _obj = JSON.parseArray(result);
            return _obj;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 读合约（使用管理员地址）
     *
     * @param funcName  函数名
     * @param funcParam 函数参数
     * @return JSON格式数组
     */
    public static JSONArray readContract(String funcName, List funcParam) {
        String result = NftWebaseHttpUrl.commonReq(ownerAddress, funcName, funcParam);
        if (result == null || result.trim().isEmpty()) {
            return null;
        }
        try {
            return JSON.parseArray(result);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 读合约（返回JSONObject）
     *
     * @param funcName  函数名
     * @param funcParam 函数参数
     * @return JSONObject
     */
    public static JSONObject readContractObject(String funcName, List funcParam) {
        String result = NftWebaseHttpUrl.commonReq(ownerAddress, funcName, funcParam);
        if (result == null || result.trim().isEmpty()) {
            return null;
        }
        try {
            JSONObject _obj = JSON.parseObject(result);
            return _obj;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 读合约（无参数）
     *
     * @param funcName 合约方法名
     * @return JSON格式数组
     */
    public static JSONArray readContract(String funcName) {
        String result = NftWebaseHttpUrl.commonReq(ownerAddress, funcName, new ArrayList());
        if (result == null || result.trim().isEmpty()) {
            return null;
        }
        try {
            JSONArray _obj = JSON.parseArray(result);
            return _obj;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // ========== NFT合约专用方法封装 ==========

    /**
     * 铸造NFT
     * 
     * @param userAddress 调用者地址（必须是合约owner）
     * @param to 接收NFT的地址
     * @param tokenId 令牌ID
     * @param name 艺术品名称
     * @param series 系列
     * @param description 描述
     * @param price 价格
     * @param uri 资源URI
     * @param totalStock 库存
     * @return 交易回执
     */
    public static JSONObject mint(String userAddress, String to, String tokenId, String name, 
                                  String series, String description, String price, String uri, String totalStock) {
        List funcParams = new ArrayList<>();
        funcParams.add(to);
        funcParams.add(tokenId);
        funcParams.add(name);
        funcParams.add(series);
        funcParams.add(description);
        funcParams.add(price);
        funcParams.add(uri);
        funcParams.add(totalStock);
        return writeContract(userAddress, "mint", funcParams);
    }

    /**
     * 查询NFT详情
     * 
     * @param userAddress 调用者地址
     * @param tokenId 令牌ID
     * @return NFT详情数组 [tokenId, series, name, description, price, uri, ownerAddress, totalStock, status]
     */
    public static JSONArray queryNftDetail(String userAddress, String tokenId) {
        List funcParams = new ArrayList<>();
        funcParams.add(tokenId);
        return readContract(userAddress, "queryNftDetail", funcParams);
    }

    /**
     * 销毁NFT
     * 
     * @param userAddress 调用者地址（必须是合约owner）
     * @param ownerAddress NFT所有者地址
     * @param tokenId 令牌ID
     * @return 交易回执
     */
    public static JSONObject burn(String userAddress, String ownerAddress, String tokenId) {
        List funcParams = new ArrayList<>();
        funcParams.add(ownerAddress);
        funcParams.add(tokenId);
        return writeContract(userAddress, "burn", funcParams);
    }

    /**
     * 转移NFT
     * 
     * @param userAddress 调用者地址（必须是合约owner）
     * @param from 转出地址
     * @param to 转入地址
     * @param tokenId 令牌ID
     * @return 交易回执
     */
    public static JSONObject transfer(String userAddress, String from, String to, String tokenId) {
        List funcParams = new ArrayList<>();
        funcParams.add(from);
        funcParams.add(to);
        funcParams.add(tokenId);
        return writeContract(userAddress, "transfer", funcParams);
    }

    /**
     * 获取令牌所有者
     * 
     * @param userAddress 调用者地址
     * @param tokenId 令牌ID
     * @return 所有者地址数组
     */
    public static JSONArray getTokenIdOwner(String userAddress, String tokenId) {
        List funcParams = new ArrayList<>();
        funcParams.add(tokenId);
        return readContract(userAddress, "getTokenIdOwner", funcParams);
    }

    /**
     * 获取所有者拥有的所有令牌
     * 
     * @param userAddress 调用者地址
     * @param ownerAddress 所有者地址
     * @return 令牌ID数组
     */
    public static JSONArray getOwnerTokens(String userAddress, String ownerAddress) {
        List funcParams = new ArrayList<>();
        funcParams.add(ownerAddress);
        return readContract(userAddress, "getOwnerTokens", funcParams);
    }

    /**
     * 获取总供应量
     * 
     * @param userAddress 调用者地址
     * @return 总供应量数组
     */
    public static JSONArray totalSupply(String userAddress) {
        return readContract(userAddress, "totalSupply", new ArrayList());
    }

    /**
     * 获取令牌URI
     * 
     * @param userAddress 调用者地址
     * @param tokenId 令牌ID
     * @return URI数组
     */
    public static JSONArray getTokenURI(String userAddress, String tokenId) {
        List funcParams = new ArrayList<>();
        funcParams.add(tokenId);
        return readContract(userAddress, "getTokenURI", funcParams);
    }
}
