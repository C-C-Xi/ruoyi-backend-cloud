package org.dromara.order.domain.vo;

import org.dromara.order.domain.OmsRefundInfo;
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
 * 退款信息视图对象 oms_refund_info
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = OmsRefundInfo.class)
public class OmsRefundInfoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ExcelProperty(value = "id")
    private Long id;

    /**
     * 退款的订单
     */
    @ExcelProperty(value = "退款的订单")
    private Long orderReturnId;

    /**
     * 退款金额
     */
    @ExcelProperty(value = "退款金额")
    private Long refund;

    /**
     * 退款交易流水号
     */
    @ExcelProperty(value = "退款交易流水号")
    private String refundSn;

    /**
     * 退款状态
     */
    @ExcelProperty(value = "退款状态")
    private Long refundStatus;

    /**
     * 退款渠道[1-支付宝，2-微信，3-银联，4-汇款]
     */
    @ExcelProperty(value = "退款渠道[1-支付宝，2-微信，3-银联，4-汇款]")
    private Long refundChannel;

    /**
     * 
     */
    @ExcelProperty(value = "")
    private String refundContent;


}
