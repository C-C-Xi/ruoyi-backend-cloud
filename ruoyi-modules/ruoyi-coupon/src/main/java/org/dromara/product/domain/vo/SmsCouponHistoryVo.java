package org.dromara.product.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.product.domain.SmsCouponHistory;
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
 * 优惠券领取历史记录视图对象 sms_coupon_history
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SmsCouponHistory.class)
public class SmsCouponHistoryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ExcelProperty(value = "id")
    private Long id;

    /**
     * 优惠券id
     */
    @ExcelProperty(value = "优惠券id")
    private Long couponId;

    /**
     * 会员id
     */
    @ExcelProperty(value = "会员id")
    private Long memberId;

    /**
     * 会员名字
     */
    @ExcelProperty(value = "会员名字")
    private String memberNickName;

    /**
     * 获取方式[0->后台赠送；1->主动领取]
     */
    @ExcelProperty(value = "获取方式[0->后台赠送；1->主动领取]")
    private Long getType;

    /**
     * 使用状态[0->未使用；1->已使用；2->已过期]
     */
    @ExcelProperty(value = "使用状态[0->未使用；1->已使用；2->已过期]")
    private Long useType;

    /**
     * 使用时间
     */
    @ExcelProperty(value = "使用时间")
    private Date useTime;

    /**
     * 订单id
     */
    @ExcelProperty(value = "订单id")
    private Long orderId;

    /**
     * 订单号
     */
    @ExcelProperty(value = "订单号")
    private Long orderSn;


}
