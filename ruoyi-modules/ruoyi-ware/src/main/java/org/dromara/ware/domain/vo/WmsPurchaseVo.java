package org.dromara.ware.domain.vo;

import org.dromara.ware.domain.WmsPurchase;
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
 * 采购信息视图对象 wms_purchase
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = WmsPurchase.class)
public class WmsPurchaseVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 采购单id
     */
    @ExcelProperty(value = "采购单id")
    private Long id;

    /**
     * 采购人id
     */
    @ExcelProperty(value = "采购人id")
    private Long assigneeId;

    /**
     * 采购人名
     */
    @ExcelProperty(value = "采购人名")
    private String assigneeName;

    /**
     * 联系方式
     */
    @ExcelProperty(value = "联系方式")
    private String phone;

    /**
     * 优先级
     */
    @ExcelProperty(value = "优先级")
    private Long priority;

    /**
     * 状态
     */
    @ExcelProperty(value = "状态")
    private Long status;

    /**
     * 仓库id
     */
    @ExcelProperty(value = "仓库id")
    private Long wareId;

    /**
     * 总金额
     */
    @ExcelProperty(value = "总金额")
    private Long amount;


}
