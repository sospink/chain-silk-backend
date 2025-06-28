package com.fisco.traces.service.handle.silk;

import com.fisco.traces.domain.silk.CopyrightRegistration;
import com.fisco.traces.domain.vo.CopyrightVo;

import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.List;

public interface CopyrightRegistrationService {

    Boolean createCopyrightRegistration(CopyrightVo copyrightVo);

    Boolean updateCopyrightRegistrationStatus(CopyrightRegistration copyrightRegistration) throws NoSuchAlgorithmException;

    List<CopyrightRegistration> queryAllCopyrightRegistration();

    List<HashMap<String, Object>> queryAllCopyrightRegistrationOptions();

    CopyrightRegistration queryCopyrightRegistrationById(String traceId);

    CopyrightRegistration queryCopyrightRegistrationByIdCard(String idCard);
}

