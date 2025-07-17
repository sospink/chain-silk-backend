package com.fisco.traces.service.handle.customized;

import java.util.HashMap;
import java.util.List;

import com.fisco.common.core.domain.AjaxResult;
import com.fisco.traces.domain.customized.CusProcess;
import com.fisco.traces.domain.silk.TraceTransport;

/**
 * 工序信息Service接口
 * 
 * @author fisco
 * @date 2025-05-29
 */
public interface ICusProcessService 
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
     * 批量删除工序信息
     *
     * @param processIds 需要删除的工序信息ID
     * @return 结果
     */
    public int deleteCusProcessByIds(String[] processIds);

    /**
     * 删除工序信息信息
     *
     * @param processId 工序信息ID
     * @return 结果
     */
    public int deleteCusProcessById(String processId);

    public List<CusProcess> selectCusProcessListBySupplierName();

    public AjaxResult getIsRawMaterial();

    List<CusProcess> selectProcessSupplierListDescOverStatus();

    TraceTransport selectTraceTransportInfoByOrderId(String orderId);

    List<CusProcess> getWeavingStatusList();

    List<CusProcess> getPrintStatusList();

    List<CusProcess> getSeamStatusList();

    List<CusProcess> getPackageStatusList();

    Integer getRawMaterialIsOutFactory(String traceId);


}
