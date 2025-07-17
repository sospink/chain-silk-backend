package com.fisco.traces.service.impl.customized;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import com.fisco.common.core.domain.AjaxResult;
import com.fisco.common.core.domain.entity.SysDept;
import com.fisco.common.core.domain.model.LoginUser;
import com.fisco.common.utils.ServletUtils;
import com.fisco.framework.web.service.TokenService;
import com.fisco.traces.domain.CusOrderTraceMap;
import com.fisco.traces.domain.CusTrans;
import com.fisco.traces.domain.TraceOrders;
import com.fisco.traces.domain.silk.TraceTransport;
import com.fisco.traces.mapper.CusOrderTraceMapMapper;
import com.fisco.traces.mapper.CusTransMapper;
import com.fisco.traces.mapper.silk.TraceTransportMapper;
import com.fisco.traces.service.handle.silk.MaterialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fisco.traces.mapper.customized.CusProcessMapper;
import com.fisco.traces.domain.customized.CusProcess;
import com.fisco.traces.service.handle.customized.ICusProcessService;

/**
 * 工序信息Service业务层处理
 * 
 * @author fisco
 * @date 2025-05-29
 */
@Service
public class CusProcessServiceImpl implements ICusProcessService 
{
    @Autowired
    private CusProcessMapper cusProcessMapper;

    @Autowired
    private TokenService tokenService;


    @Autowired
    private CusOrderTraceMapMapper cusOrderTraceMapMapper;

    @Autowired
    private MaterialService materialService;

    @Autowired
    private TraceTransportMapper traceTransportMapper;

    /**
     * 查询工序信息
     * 
     * @param processId 工序信息ID
     * @return 工序信息
     */
    @Override
    public CusProcess selectCusProcessById(String processId)
    {
        return cusProcessMapper.selectCusProcessById(processId);
    }

    /**
     * 查询工序信息列表
     *
     * @param cusProcess 工序信息
     * @return 工序信息
     */
    @Override
    public List<CusProcess> selectCusProcessList(CusProcess cusProcess)
    {
        return cusProcessMapper.selectCusProcessList(cusProcess);
    }

    /**
     * 新增工序信息
     * 
     * @param cusProcess 工序信息
     * @return 结果
     */
    @Override
    public int insertCusProcess(CusProcess cusProcess)
    {
        return cusProcessMapper.insertCusProcess(cusProcess);
    }

    /**
     * 修改工序信息
     * 
     * @param cusProcess 工序信息
     * @return 结果
     */
    @Override
    public int updateCusProcess(CusProcess cusProcess)
    {
        return cusProcessMapper.updateCusProcess(cusProcess);
    }

    /**
     * 批量删除工序信息
     * 
     * @param processIds 需要删除的工序信息ID
     * @return 结果
     */
    @Override
    public int deleteCusProcessByIds(String[] processIds)
    {
        return cusProcessMapper.deleteCusProcessByIds(processIds);
    }

    /**
     * 删除工序信息信息
     * 
     * @param processId 工序信息ID
     * @return 结果
     */
    @Override
    public int deleteCusProcessById(String processId)
    {
        return cusProcessMapper.deleteCusProcessById(processId);
    }

    @Override
    public List<CusProcess> selectCusProcessListBySupplierName() {
        LoginUser loginUser = tokenService.getLoginUser(ServletUtils.getRequest());
        String deptName = loginUser.getUser().getDept().getDeptName();

        // 根据部门名称查询订单信息列表
        CusProcess cusProcess = new CusProcess();
        cusProcess.setSupplier(deptName);
        List<CusProcess> cusProcessList = cusProcessMapper.selectCusProcessList(cusProcess);

        // 原料厂商 119
        int deptId = loginUser.getUser().getDept().getParentId().intValue();
        if (deptId == 119)
        {
            return cusProcessList.stream()
                    .filter(item -> item.getRawStatus() == 0)
                    .collect(Collectors.toList());
        }
        // 生产厂商 123
        if (deptId == 123) {
            // 如果织造、印染、缝制、包装工序状态为0，则返回对应未完成的工序
            List<CusProcess> filteredProcesses = new ArrayList<>();
            for (CusProcess process : cusProcessList) {
                String processName = process.getProcessName();
                if (processName == null) {
                    continue;
                }
                // 根据工序名称判断对应状态
                if ("织造".equals(processName) && process.getWeavingStatus() != null && process.getWeavingStatus() == 0) {
                    filteredProcesses.add(process);
                }
                if ("印染".equals(processName) && process.getPrintStatus() != null && process.getPrintStatus() == 0) {
                    filteredProcesses.add(process);
                }
                if ("缝制".equals(processName) && process.getSeamStatus() != null && process.getSeamStatus() == 0) {
                    filteredProcesses.add(process);
                }
                if ("包装".equals(processName) && process.getPackageStatus() != null && process.getPackageStatus() == 0) {
                    filteredProcesses.add(process);
                }
            }
            // 替换原来的工序列表为过滤后的列表
            cusProcessList = filteredProcesses;
        }
        return cusProcessList;
    }

    @Override
    public AjaxResult getIsRawMaterial() {
        Long parentId = tokenService.getLoginUser(ServletUtils.getRequest()).getUser().getDept().getParentId();
        if (parentId == 119) {
            return AjaxResult.success("true");
        }
        return AjaxResult.success("false");
    }

    @Override
    public List<CusProcess> selectProcessSupplierListDescOverStatus() {
        LoginUser loginUser = tokenService.getLoginUser(ServletUtils.getRequest());
        String deptName = loginUser.getUser().getDept().getDeptName();

        // 根据部门名称查询订单信息列表
        CusProcess cusProcess = new CusProcess();
        cusProcess.setSupplier(deptName);
        List<CusProcess> cusProcessList = cusProcessMapper.selectCusProcessList(cusProcess);
        // 原料厂商 119
        int deptId = loginUser.getUser().getDept().getParentId().intValue();
        if (deptId == 119)
        {
            return cusProcessList.stream()
                    .filter(item -> item.getRawStatus() == 1)
                    .collect(Collectors.toList());
        }
        // 生产厂商 123
        if (deptId == 123) {
            // 如果织造、印染、缝制、包装工序状态为0，则返回对应未完成的工序
            List<CusProcess> filteredProcesses = new ArrayList<>();
            for (CusProcess process : cusProcessList) {
                String processName = process.getProcessName();
                if (processName == null) {
                    continue;
                }
                // 根据工序名称判断对应状态
                if ("织造".equals(processName) && process.getWeavingStatus() != null && process.getWeavingStatus() == 1) {
                    filteredProcesses.add(process);
                }
                if ("印染".equals(processName) && process.getPrintStatus() != null && process.getPrintStatus() == 1) {
                    filteredProcesses.add(process);
                }
                if ("缝制".equals(processName) && process.getSeamStatus() != null && process.getSeamStatus() == 1) {
                    filteredProcesses.add(process);
                }
                if ("包装".equals(processName) && process.getPackageStatus() != null && process.getPackageStatus() == 1) {
                    filteredProcesses.add(process);
                }
            }
            // 替换原来的工序列表为过滤后的列表
            cusProcessList = filteredProcesses;
        }
        return cusProcessList;
    }

    @Override
    public TraceTransport selectTraceTransportInfoByOrderId(String orderId) {
        // 查询当前的部门ID
        int deptId = tokenService.getLoginUser(ServletUtils.getRequest()).getUser().getDept().getDeptId().intValue();
        CusOrderTraceMap cusOrderTraceMap = cusOrderTraceMapMapper.selectCusOrderTraceMapByOrderId(orderId);
        return materialService.getTraceTransportInfoByTraceIdAndDeptId(cusOrderTraceMap.getTraceId(),deptId);
    }

    @Override
    public List<CusProcess> getWeavingStatusList() {
        String deptName = tokenService.getLoginUser(ServletUtils.getRequest()).getUser().getDept().getDeptName();

        String processName = "织造";

        Integer processStatus = 0;

        return cusProcessMapper.getWeavingStatusList(deptName,processName,processStatus);
    }

    @Override
    public List<CusProcess> getPrintStatusList() {
        String deptName = tokenService.getLoginUser(ServletUtils.getRequest()).getUser().getDept().getDeptName();

        String processName = "印染";

        Integer processStatus = 0;

        return cusProcessMapper.getPrintStatusList(deptName,processName,processStatus);
    }

    @Override
    public List<CusProcess> getSeamStatusList() {
        String deptName = tokenService.getLoginUser(ServletUtils.getRequest()).getUser().getDept().getDeptName();

        String processName = "缝制";

        Integer processStatus = 0;

        return cusProcessMapper.getSeamStatusList(deptName,processName,processStatus);
    }

    @Override
    public List<CusProcess> getPackageStatusList() {
        String deptName = tokenService.getLoginUser(ServletUtils.getRequest()).getUser().getDept().getDeptName();

        String processName = "包装";

        Integer processStatus = 0;

        return cusProcessMapper.getPackageStatusList(deptName,processName,processStatus);
    }

    @Override
    public Integer getRawMaterialIsOutFactory(String traceId) {
        SysDept dept = tokenService.getLoginUser(ServletUtils.getRequest()).getUser().getDept();
        TraceTransport traceTransport = traceTransportMapper.getRawMaterialIsOutFactory(traceId,dept.getDeptName(),dept.getDeptId().intValue());
        if (traceTransport != null) {
            if ( traceTransport.getOutFactoryStatus() == 1)
            {
                return 1;
            }else  {
                return 0;
            }
        }
        return 0;
    }
}
