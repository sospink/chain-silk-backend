package com.fisco.traces.domain;

import java.math.BigDecimal;

import com.fisco.common.core.domain.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fisco.common.annotation.Excel;


/**
 * 商品信息对象 cus_product
 * 
 * @author fisco
 * @date 2025-06-09
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CusProduct extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 商品ID */
    private Integer id;

    /** 商品名称 */
    @Excel(name = "商品名称")
    private String name;

    /** 商品标题 */
    @Excel(name = "商品标题")
    private String title;

    /** 商品价格 */
    @Excel(name = "商品价格")
    private BigDecimal price;

    /** 库存数量 */
    @Excel(name = "库存数量")
    private Integer stockNum;

    /** 商品货号 */
    @Excel(name = "商品货号")
    private String productNumber;

    /** 尺码 */
    @Excel(name = "尺码")
    private String size;

    /** 是否加大码 */
    @Excel(name = "是否加大码")
    private Integer bigger;

    /** 材质 */
    @Excel(name = "材质")
    private String material;

    /** 产地 */
    @Excel(name = "产地")
    private String origin;

    /** 生产日期 */
    @Excel(name = "生产日期")
    private String productionDate;

    /** 工艺描述 */
    @Excel(name = "工艺描述")
    private String technology;

    /** 详情描述1 */
    @Excel(name = "详情描述1")
    private String content1;

    /** 详情描述2 */
    @Excel(name = "详情描述2")
    private String content2;

    /** 详情描述3 */
    @Excel(name = "详情描述3")
    private String content3;

    /** 艺术家姓名 */
    @Excel(name = "艺术家姓名")
    private String artistName;

    /** 艺术家头像URL */
    @Excel(name = "艺术家头像URL")
    private String artistImgUrl;

    /** 从艺时间（年） */
    @Excel(name = "从艺时间", readConverterExp = "年=")
    private Integer artistExperienceYears;

    /** 艺术家标签
 */
    @Excel(name = "艺术家标签")
    private String artistTags;

    /** 制作工时（小时） */
    @Excel(name = "制作工时", readConverterExp = "小=时")
    private Integer productionHours;

    /** 工序描述 */
    @Excel(name = "工序描述")
    private String productionProcesses;

    /** 模特展示视频URL */
    @Excel(name = "模特展示视频URL")
    private String modelUrl;

    /** 展示图URL */
    @Excel(name = "展示图URL")
    private String zhanshiUrl;

    /** 图片1URL */
    @Excel(name = "图片1URL")
    private String img1Url;

    /** 图片2URL */
    @Excel(name = "图片2URL")
    private String img2Url;

    /** 图片3URL */
    @Excel(name = "图片3URL")
    private String img3Url;

    /** 图片4URL */
    @Excel(name = "图片4URL")
    private String img4Url;

    /** 商品溯源ID */
    @Excel(name = "商品溯源ID")
    private String traceId;

    /** 版权信息ID */
    @Excel(name = "版权信息ID")
    private String copyrightId;

    /** 商品所属部门 */
    @Excel(name = "部门名称")
    private String dept;

    /** 商品的颜色 */
    @Excel(name = "商品颜色")
    private String color;

    /** 织造方式 */
    private String weavingMethod;

}
