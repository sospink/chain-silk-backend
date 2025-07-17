package com.fisco.traces.mapper.customized;

import java.util.List;
import com.fisco.traces.domain.customized.CusProcess;
import org.apache.ibatis.annotations.Param;

/**
 * 工序信息Mapper接口
 * 
 * @author fisco
 * @date 2025-05-29
 */
public interface CusProcessMapper 
{
    /**
     * 查询工序信息
     * 
     * @param processId 工序信息ID
     * @return 工序信息
     */
    public CusProcess selectCusProcessById(String processId);

    /**
     * 查询工序信息列表
     * 
     * @param cusProcess 工序信息
     * @return 工序信息集合
     */
    public List<CusProcess> selectCusProcessList(CusProcess cusProcess);

    /**
     * 新增工序信息
     * 
     * @param cusProcess 工序信息
     * @return 结果
     */
    public int insertCusProcess(CusProcess cusProcess);

    /**
     * 修改工序信息
     * 
     * @param cusProcess 工序信息
     * @return 结果
     */
    public int updateCusProcess(CusProcess cusProcess);

    /**
     * 删除工序信息
     * 
     * @param processId 工序信息ID
     * @return 结果
     */
    public int deleteCusProcessById(String processId);

    /**
     * 批量删除工序信息
     * 
     * @param processIds 需要删除的数据ID
     * @return 结果
     */
    public int deleteCusProcessByIds(String[] processIds);


    /**
     * 查询工序信息根据订单ID和工序
     */

    public CusProcess selectCusProcessByOrderIdAndName(@Param(value = "orderId") String orderId, @Param(value = "processName") String processName);

    public List<CusProcess> selectCusProcessByOrderIdAndSupplier(@Param(value = "orderId") String orderId, @Param(value = "supplier") String supplier);


    List<CusProcess> getWeavingStatusList(
            @Param(value = "deptName") String deptName,
            @Param(value = "processName") String processName,
            @Param(value = "processStatus") Integer processStatus
    );

    List<CusProcess> getPrintStatusList(
            @Param(value = "deptName") String deptName,
            @Param(value = "processName") String processName,
            @Param(value = "processStatus") Integer processStatus
    );

    List<CusProcess> getSeamStatusList(
            @Param(value = "deptName") String deptName,
            @Param(value = "processName") String processName,
            @Param(value = "processStatus") Integer processStatus
    );

    List<CusProcess> getPackageStatusList(
            @Param(value = "deptName") String deptName,
            @Param(value = "processName") String processName,
            @Param(value = "processStatus") Integer processStatus
    );
}
