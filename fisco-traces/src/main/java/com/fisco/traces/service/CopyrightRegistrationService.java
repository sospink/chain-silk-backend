package com.fisco.traces.service;

import com.fisco.traces.domain.CopyrightRegistration;

import java.security.NoSuchAlgorithmException;
import java.util.List;

public interface CopyrightRegistrationService {

    Boolean createCopyrightRegistration(CopyrightRegistration copyrightRegistration);

    Boolean updateCopyrightRegistrationStatus(CopyrightRegistration copyrightRegistration) throws NoSuchAlgorithmException;

    List<CopyrightRegistration> queryAllCopyrightRegistration();
}

