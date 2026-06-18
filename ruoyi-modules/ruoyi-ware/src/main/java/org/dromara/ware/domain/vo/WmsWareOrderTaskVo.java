package org.dromara.ware.domain.vo;

import org.dromara.ware.domain.WmsWareOrderTask;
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
 * 库存工作单视图对象 wms_ware_order_task
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = WmsWareOrderTask.class)
public class WmsWareOrderTaskVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ExcelProperty(value = "id")
    private Long id;

    /**
     * order_id
     */
    @ExcelProperty(value = "order_id")
    private Long orderId;

    /**
     * order_sn
     */
    @ExcelProperty(value = "order_sn")
    private String orderSn;

    /**
     * 收货人
     */
    @ExcelProperty(value = "收货人")
    private String consignee;

    /**
     * 收货人电话
     */
    @ExcelProperty(value = "收货人电话")
    private String consigneeTel;

    /**
     * 配送地址
     */
    @ExcelProperty(value = "配送地址")
    private String deliveryAddress;

    /**
     * 订单备注
     */
    @ExcelProperty(value = "订单备注")
    private String orderComment;

    /**
     * 付款方式【 1:在线付款 2:货到付款】
     */
    @ExcelProperty(value = "付款方式【 1:在线付款 2:货到付款】")
    private Long paymentWay;

    /**
     * 任务状态
     */
    @ExcelProperty(value = "任务状态")
    private Long taskStatus;

    /**
     * 订单描述
     */
    @ExcelProperty(value = "订单描述")
    private String orderBody;

    /**
     * 物流单号
     */
    @ExcelProperty(value = "物流单号")
    private String trackingNo;

    /**
     * 仓库id
     */
    @ExcelProperty(value = "仓库id")
    private Long wareId;

    /**
     * 工作单备注
     */
    @ExcelProperty(value = "工作单备注")
    private String taskComment;


}
