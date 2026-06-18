package org.dromara.product.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 优惠券信息对象 sms_coupon
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sms_coupon")
public class SmsCoupon extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 优惠卷类型[0->全场赠券；1->会员赠券；2->购物赠券；3->注册赠券]
     */
    private Long couponType;

    /**
     * 优惠券图片
     */
    private String couponImg;

    /**
     * 优惠卷名字
     */
    private String couponName;

    /**
     * 数量
     */
    private Long num;

    /**
     * 金额
     */
    private Long amount;

    /**
     * 每人限领张数
     */
    private Long perLimit;

    /**
     * 使用门槛
     */
    private Long minPoint;

    /**
     * 开始时间
     */
    private Date startTime;

    /**
     * 结束时间
     */
    private Date endTime;

    /**
     * 使用类型[0->全场通用；1->指定分类；2->指定商品]
     */
    private Long useType;

    /**
     * 备注
     */
    private String note;

    /**
     * 发行数量
     */
    private Long publishCount;

    /**
     * 已使用数量
     */
    private Long useCount;

    /**
     * 领取数量
     */
    private Long receiveCount;

    /**
     * 可以领取的开始日期
     */
    private Date enableStartTime;

    /**
     * 可以领取的结束日期
     */
    private Date enableEndTime;

    /**
     * 优惠码
     */
    private String code;

    /**
     * 可以领取的会员等级[0->不限等级，其他-对应等级]
     */
    private Long memberLevel;

    /**
     * 发布状态[0-未发布，1-已发布]
     */
    private Long publish;

    /**
     * 删除标志（0代表存在 1代表删除）
     */
    @TableLogic
    private String delFlag;


}
