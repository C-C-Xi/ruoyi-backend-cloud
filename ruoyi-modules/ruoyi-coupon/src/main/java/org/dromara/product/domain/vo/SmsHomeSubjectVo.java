package org.dromara.product.domain.vo;

import org.dromara.product.domain.SmsHomeSubject;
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
 * 首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】视图对象 sms_home_subject
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SmsHomeSubject.class)
public class SmsHomeSubjectVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ExcelProperty(value = "id")
    private Long id;

    /**
     * 专题名字
     */
    @ExcelProperty(value = "专题名字")
    private String name;

    /**
     * 专题标题
     */
    @ExcelProperty(value = "专题标题")
    private String title;

    /**
     * 专题副标题
     */
    @ExcelProperty(value = "专题副标题")
    private String subTitle;

    /**
     * 显示状态
     */
    @ExcelProperty(value = "显示状态")
    private Long status;

    /**
     * 详情连接
     */
    @ExcelProperty(value = "详情连接")
    private String url;

    /**
     * 排序
     */
    @ExcelProperty(value = "排序")
    private Long sort;

    /**
     * 专题图片地址
     */
    @ExcelProperty(value = "专题图片地址")
    private String img;


}
