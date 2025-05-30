package com.fisco.traces.service.handle.silk;

import com.fisco.traces.domain.silk.CopyrightRegistration;

import java.security.NoSuchAlgorithmException;
import java.util.List;

public interface CopyrightRegistrationService {

    Boolean createCopyrightRegistration(CopyrightRegistration copyrightRegistration);

    Boolean updateCopyrightRegistrationStatus(CopyrightRegistration copyrightRegistration) throws NoSuchAlgorithmException;

    List<CopyrightRegistration> queryAllCopyrightRegistration();
}

