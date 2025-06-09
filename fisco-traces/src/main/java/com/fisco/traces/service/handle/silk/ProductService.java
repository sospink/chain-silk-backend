package com.fisco.traces.service.handle.silk;

import com.fisco.traces.domain.silk.OperationRecord;
import com.fisco.traces.domain.silk.ProductionInfo;
import com.fisco.traces.domain.silk.TraceTask;
import com.fisco.traces.domain.vo.CropsVo;
import com.fisco.traces.domain.vo.ProductVo;

import java.util.HashMap;
import java.util.List;
import java.util.Objects;

public interface ProductService {
    List<CropsVo> queryCropsList(Integer deptId);

    List<ProductVo> queryRetailerProductList(Integer deptId);

    List<OperationRecord> queryOperationByCropsId(String cropsId);

    int addTask(TraceTask traceTask);

    int updateMachingStatus(CropsVo cropsVo);

    Boolean createOperation(OperationRecord record);

    Boolean createProductInfo(ProductionInfo productionInfo);

    TraceTask queryTaskByCropsId(String cropsId);

    ProductionInfo queryProductInfoByCropsId(String cropsId);

    int updateProductWriteStatus(String cropsId);

    List<TraceTask> queryTaskList();

    int productOutFactory(String cropsId);

    List<HashMap<String, Object>> queryRetailerProductListOptions(Integer deptId);
}
