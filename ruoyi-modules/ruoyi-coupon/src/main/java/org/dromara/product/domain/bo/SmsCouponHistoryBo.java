package org.dromara.product.domain.bo;

import org.dromara.product.domain.SmsCouponHistory;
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
 * 优惠券领取历史记录业务对象 sms_coupon_history
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = SmsCouponHistory.class, reverseConvertGenerate = false)
public class SmsCouponHistoryBo extends BaseEntity {

    /**
     * id
     */
    @NotNull(message = "id不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 优惠券id
     */
    private Long couponId;

    /**
     * 会员id
     */
    private Long memberId;

    /**
     * 会员名字
     */
    private String memberNickName;

    /**
     * 获取方式[0->后台赠送；1->主动领取]
     */
    private Long getType;

    /**
     * 使用状态[0->未使用；1->已使用；2->已过期]
     */
    private Long useType;

    /**
     * 使用时间
     */
    private Date useTime;

    /**
     * 订单id
     */
    private Long orderId;

    /**
     * 订单号
     */
    private Long orderSn;


}
