package org.dromara.product.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.product.domain.SmsHomeAdv;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 首页轮播广告视图对象 sms_home_adv
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SmsHomeAdv.class)
public class SmsHomeAdvVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ExcelProperty(value = "id")
    private Long id;

    /**
     * 名字
     */
    @ExcelProperty(value = "名字")
    private String name;

    /**
     * 图片地址
     */
    @ExcelProperty(value = "图片地址")
    private String pic;

    /**
     * 开始时间
     */
    @ExcelProperty(value = "开始时间")
    private Date startTime;

    /**
     * 结束时间
     */
    @ExcelProperty(value = "结束时间")
    private Date endTime;

    /**
     * 状态
     */
    @ExcelProperty(value = "状态")
    private Long status;

    /**
     * 点击数
     */
    @ExcelProperty(value = "点击数")
    private Long clickCount;

    /**
     * 广告详情连接地址
     */
    @ExcelProperty(value = "广告详情连接地址")
    private String url;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String note;

    /**
     * 排序
     */
    @ExcelProperty(value = "排序")
    private Long sort;

    /**
     * 发布者
     */
    @ExcelProperty(value = "发布者")
    private Long publisherId;

    /**
     * 审核者
     */
    @ExcelProperty(value = "审核者")
    private Long authId;


}
