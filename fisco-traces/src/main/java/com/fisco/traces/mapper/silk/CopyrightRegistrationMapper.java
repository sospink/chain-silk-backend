package com.fisco.traces.mapper.silk;

import com.fisco.traces.domain.silk.CopyrightRegistration;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CopyrightRegistrationMapper {
    /**
     * 新增版权信息
     * @param copyrightRegistration
     */
    void insert(CopyrightRegistration copyrightRegistration);


    void update(CopyrightRegistration copyrightRegistration);


    List<CopyrightRegistration> selectAll();

    CopyrightRegistration queryCopyrightRegistrationById(String traceId);

    CopyrightRegistration queryCopyrightRegistrationByIdCard(String idCard);
}
