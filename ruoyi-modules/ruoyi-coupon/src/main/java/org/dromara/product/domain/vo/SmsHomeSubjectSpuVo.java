package org.dromara.product.domain.vo;

import org.dromara.product.domain.SmsHomeSubjectSpu;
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
 * 专题商品视图对象 sms_home_subject_spu
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SmsHomeSubjectSpu.class)
public class SmsHomeSubjectSpuVo implements Serializable {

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
     * 专题id
     */
    @ExcelProperty(value = "专题id")
    private Long subjectId;

    /**
     * spu_id
     */
    @ExcelProperty(value = "spu_id")
    private Long spuId;

    /**
     * 排序
     */
    @ExcelProperty(value = "排序")
    private Long sort;


}
