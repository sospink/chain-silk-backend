package com.fisco.traces.service.impl;


import com.alibaba.fastjson.JSONObject;
import com.fisco.common.core.domain.entity.SysUser;
import com.fisco.traces.domain.CopyrightRegistration;
import com.fisco.traces.mapper.CopyrightRegistrationMapper;
import com.fisco.traces.service.CopyrightRegistrationService;
import com.fisco.traces.utils.CopyrightRegistrationWebaseUrl;
import com.fisco.traces.utils.TraceWebaseHttpUrl;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Service
@Log4j2
public class CopyrightRegistrationServiceImpl implements CopyrightRegistrationService {
    @Resource
    CopyrightRegistrationMapper copyrightRegistrationMapper;
    @Override
    public Boolean createCopyrightRegistration(CopyrightRegistration copyrightRegistration) {
        copyrightRegistration.setCreateTime(String.valueOf(System.currentTimeMillis()));
        copyrightRegistration.setStatus("0");
        copyrightRegistrationMapper.insert(copyrightRegistration);
        return true;
    }

    @Override
    public Boolean updateCopyrightRegistrationStatus(CopyrightRegistration copyrightRegistration) throws NoSuchAlgorithmException {

        MessageDigest instance = MessageDigest.getInstance("SHA-256");
        String input = copyrightRegistration.getCopyrightRegistrationNum()+
                copyrightRegistration.getCopyrightWork()+
                copyrightRegistration.getCopyrightWorkName()+
                copyrightRegistration.getCreateTime()+
                copyrightRegistration.getIdCard()+
                copyrightRegistration.getOwner();
        byte[] digest = instance.digest(input.getBytes());
        String string = Arrays.toString(digest);
        System.out.println(string);
        copyrightRegistration.setHash(string);
        copyrightRegistration.setStatus("1");
        copyrightRegistrationMapper.update(copyrightRegistration);
        List funcParams = new ArrayList<>(); //创建参数列表
        funcParams.add(copyrightRegistration.getCopyrightRegistrationNum());
        funcParams.add(copyrightRegistration.getCreateTime());
        funcParams.add(copyrightRegistration.getOwner());
        funcParams.add(copyrightRegistration.getIdCard());
        funcParams.add(copyrightRegistration.getCopyrightWork());
        funcParams.add(copyrightRegistration.getPhone());
        funcParams.add(copyrightRegistration.getCopyrightWorkName());
        funcParams.add(copyrightRegistration.getStatus());
        funcParams.add(copyrightRegistration.getHash());

        JSONObject res = CopyrightRegistrationWebaseUrl.initialize( "", funcParams);
        if (res == null) {
            log.info("createTransport发布失败：发布信息上链失败");
            return false;
        }
        return true;
    }

    @Override
    public List<CopyrightRegistration> queryAllCopyrightRegistration() {
        return copyrightRegistrationMapper.selectAll();
    }
}
