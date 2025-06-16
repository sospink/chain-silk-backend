package com.fisco.traces.service.impl.silk;


import com.alibaba.fastjson.JSONObject;
import com.fisco.traces.domain.CopyrightDetail;
import com.fisco.traces.domain.silk.CopyrightRegistration;
import com.fisco.traces.domain.vo.CopyrightVo;
import com.fisco.traces.mapper.CopyrightDetailMapper;
import com.fisco.traces.mapper.silk.CopyrightRegistrationMapper;
import com.fisco.traces.service.handle.silk.CopyrightRegistrationService;
import com.fisco.traces.utils.CopyrightRegistrationWebaseUrl;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;

@Service
@Log4j2
public class CopyrightRegistrationServiceImpl implements CopyrightRegistrationService {
    @Resource
    CopyrightRegistrationMapper copyrightRegistrationMapper;

    @Autowired
    private CopyrightDetailMapper copyrightDetailMapper;

    @Override
    @Transactional(rollbackFor = RuntimeException.class)
    public Boolean createCopyrightRegistration(CopyrightVo copyrightVo) {
        CopyrightRegistration copyrightRegistration = new CopyrightRegistration();
        copyrightRegistration.setCopyrightWorkName(copyrightVo.getWorkName());
        copyrightRegistration.setOwner(copyrightVo.getName());
        copyrightRegistration.setIdCard(copyrightVo.getIdCard());
        copyrightRegistration.setPhone(copyrightVo.getPhone());
        copyrightRegistration.setCopyrightWork(copyrightVo.getAddress());
        copyrightRegistration.setCreateTime(String.valueOf(System.currentTimeMillis()));
        copyrightRegistration.setStatus("0");

        CopyrightDetail copyrightDetail = new CopyrightDetail();
        copyrightDetail.setAddress(copyrightVo.getAddress());
        copyrightDetail.setEmail(copyrightVo.getEmail());
        copyrightDetail.setIdCard(copyrightVo.getIdCard());
        copyrightDetail.setWorkDesc(copyrightVo.getWorkDesc());
        MultipartFile workFile = copyrightVo.getWorkFile();
        if (workFile == null || workFile.isEmpty()) {
            throw new RuntimeException("上传的文件为空");
        }

        try {
            byte[] fileBytes = workFile.getBytes();
            System.out.println("WorkFile: " + workFile.getOriginalFilename() + ", size: " + workFile.getSize());
            System.out.println("File bytes length: " + fileBytes.length);
            copyrightDetail.setWorkFile(fileBytes);
        } catch (IOException e) {
            throw new RuntimeException("读取文件失败", e);
        }

        copyrightRegistrationMapper.insert(copyrightRegistration);
        copyrightDetailMapper.insertCopyrightDetail(copyrightDetail);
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

    @Override
    public List<HashMap<String, Object>> queryAllCopyrightRegistrationOptions() {
        List<CopyrightRegistration> copyrightRegistrations = copyrightRegistrationMapper.selectAll();
        List<HashMap<String, Object>> copyrightListOptions = new ArrayList<>();
        copyrightRegistrations.forEach(copyrightRegistration -> {
            HashMap<String, Object> option = new HashMap<>();
            option.put("idCard", copyrightRegistration.getIdCard());
            copyrightListOptions.add(option);
        });
        return copyrightListOptions;
    }

    @Override
    public CopyrightRegistration queryCopyrightRegistrationById(String traceId) {
        return copyrightRegistrationMapper.queryCopyrightRegistrationById(traceId);
    }
}
