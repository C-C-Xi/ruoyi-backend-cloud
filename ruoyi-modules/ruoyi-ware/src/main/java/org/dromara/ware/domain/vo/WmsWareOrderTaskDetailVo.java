package org.dromara.ware.domain.vo;

import org.dromara.ware.domain.WmsWareOrderTaskDetail;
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
 * 库存工作单视图对象 wms_ware_order_task_detail
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = WmsWareOrderTaskDetail.class)
public class WmsWareOrderTaskDetailVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ExcelProperty(value = "id")
    private Long id;

    /**
     * sku_id
     */
    @ExcelProperty(value = "sku_id")
    private Long skuId;

    /**
     * sku_name
     */
    @ExcelProperty(value = "sku_name")
    private String skuName;

    /**
     * 购买个数
     */
    @ExcelProperty(value = "购买个数")
    private Long skuNum;

    /**
     * 工作单id
     */
    @ExcelProperty(value = "工作单id")
    private Long taskId;


}
