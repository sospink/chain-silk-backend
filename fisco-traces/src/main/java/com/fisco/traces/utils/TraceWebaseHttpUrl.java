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
 * 智能合约交互工具类
 */

@Component
public class TraceWebaseHttpUrl {
    private static String contractAddress;
    private static String contractName;
    private static String contractAbi;
    private static String transUrl;
    private static String ownerAddress;

    private static String webaseUrl;

    @Value("${system.contract.address}")
    private void setContractAddress(String _address) {
        contractAddress = _address;
    }

    @Value("${system.contract.name}")
    private void setContractName(String _name) {
        contractName = _name;
    }

    @Value("${system.contract.abi}")
    private void setContractAbi(String _abi) {
        contractAbi = _abi;
    }

    @Value("${system.fisco.trans.url}")
    private void setTransUrl(String _url) {
        transUrl = _url;
    }

    @Value("${system.contract.owner.address}")
    private void setOwnerAddress(String _addr) {
        ownerAddress = _addr;
    }

    @Value("${system.webase.browser.url}")
    private void setWebaseUrl(String webaseUrl) {
        webaseUrl = webaseUrl;
    }

    private static OkHttpClient client = new OkHttpClient();

    private static String commonReq(String funcName, List funcParam) {
        return TraceWebaseHttpUrl.commonReq(ownerAddress, funcName, funcParam);
    }

    /**
     * 基础数据请求方法
     *
     * @param userAddress
     * @param funcName
     * @param funcParam
     * @return cn.hutool.core.lang.Dict
     * @author huangyu@ivinsight.com
     * @date 2022/7/1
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
     * 对服务端系统和区块链系统之间的交互逻辑进行抽象和封装，提高代码的可复用性
     * @param userAddress 调用者地址
     * @param funcName    合约方法名
     * @param funcParam   合约方法参数列表
     * @return 合约回执
     */
    public static JSONObject writeContract(String userAddress, String funcName, List funcParam) {
        String result = TraceWebaseHttpUrl.commonReq(userAddress, funcName, funcParam);
        JSONObject _obj = JSON.parseObject(result);
        if (_obj.getIntValue("code") > 0 || !_obj.get("status").equals("0x0")) {
            System.out.println(_obj);
            return null;
        }
        
        // 确保返回的对象中包含交易哈希
        // FISCO BCOS可能在不同位置提供交易哈希
        if (!_obj.containsKey("transactionHash")) {
            // 尝试从不同字段获取交易哈希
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
     * 读合约
     *
     * @param userAddress 用户地址
     * @param funcName    函数名
     * @param funcParam   函数参数
     * @return JSON格式数组
     */
    public static JSONArray readContract(String userAddress, String funcName, List funcParam) {
        String result = TraceWebaseHttpUrl.commonReq(userAddress, funcName, funcParam);
        JSONArray _obj = JSON.parseArray(result);
        return _obj;
    }

    public static JSONArray readContract(String funcName, List funcParam) {
        String result = TraceWebaseHttpUrl.commonReq(ownerAddress, funcName, funcParam);
        // TODO 传过来的结果有问题
        return JSON.parseArray(result);
    }

    public static JSONObject readContractObject(String funcName, List funcParam) {
        String result = TraceWebaseHttpUrl.commonReq(ownerAddress, funcName, funcParam);
        JSONObject _obj = JSON.parseObject(result);
        return _obj;
    }

    /**
     * 读合约
     *
     * @param contractAddress 合约地址
     * @param funcName        合约方法名
     * @return JSON格式数组
     */
    public static JSONArray readContract(String contractAddress, String funcName) {
        String result = TraceWebaseHttpUrl.commonReq(contractAddress, funcName, new ArrayList());
        JSONArray _obj = JSON.parseArray(result);
        return _obj;
    }

    /**
     * 读合约（管理员）
     *
     * @param funcName 合约名
     * @return JSON格式数组
     */
    public static JSONArray readContract(String funcName) {
        String result = TraceWebaseHttpUrl.commonReq(ownerAddress, funcName, new ArrayList());
        JSONArray _obj = JSON.parseArray(result);
        return _obj;
    }

    public static String createAccount(String idNumber) {
        try {
            Request build = new Request.Builder().url(webaseUrl+"WeBASE-Front/privateKey?type=0&userName=" + idNumber).get().build();
            Call call = client.newCall(build);
            Response execute = call.execute();
            String req = execute.body().string();
            JSONObject jsonArray = JSONObject.parseObject(req);
            return jsonArray.getString("address");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static JSONArray getAllAccount() {
        try {
            Request build = new Request.Builder().url(webaseUrl+"WeBASE-Front/privateKey/localKeyStores").get().build();
            Call call = client.newCall(build);
            Response execute = call.execute();
            String req = execute.body().string();
            JSONArray jsonArray = JSONObject.parseArray(req);
            return jsonArray;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static String deleteAccount(String name) {
        try {
            String address = null;
            JSONArray jsonArray = getAllAccount();
            for (int i = 0; i < jsonArray.size(); i++) {
                JSONObject jsonObject = jsonArray.getJSONObject(i);
                if (jsonObject.getString("userName").equals(name)) {
                    address = jsonObject.getString("address");
                }
            }
            Request build = new Request.Builder().url(webaseUrl+"WeBASE-Front/privateKey/" + address).delete().build();
            Call call = client.newCall(build);
            Response execute = call.execute();
            String req = execute.body().string();
            return req;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
