package org.dromara.product.domain.bo;

import org.dromara.product.domain.SmsCoupon;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 优惠券信息业务对象 sms_coupon
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = SmsCoupon.class, reverseConvertGenerate = false)
public class SmsCouponBo extends BaseEntity {

    /**
     * id
     */
    @NotNull(message = "id不能为空", groups = { EditGroup.class })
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


}
