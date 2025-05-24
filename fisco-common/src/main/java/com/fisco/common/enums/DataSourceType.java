package com.fisco.common.enums;

/**
 * 数据源
 * 
 * @author fisco
 */
public enum DataSourceType
{
    /**
     * 主库
     */
    MASTER,

    /**
     * 从库1 qrtz
     */
    QRTZ,

    /**
     * 从库2 trace
     */
    TRACE
}
