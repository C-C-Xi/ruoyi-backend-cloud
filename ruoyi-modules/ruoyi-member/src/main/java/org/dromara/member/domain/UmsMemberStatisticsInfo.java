package org.dromara.member.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 会员统计信息对象 ums_member_statistics_info
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ums_member_statistics_info")
public class UmsMemberStatisticsInfo extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 会员id
     */
    private Long memberId;

    /**
     * 累计消费金额
     */
    private Long consumeAmount;

    /**
     * 累计优惠金额
     */
    private Long couponAmount;

    /**
     * 订单数量
     */
    private Long orderCount;

    /**
     * 优惠券数量
     */
    private Long couponCount;

    /**
     * 评价数
     */
    private Long commentCount;

    /**
     * 退货数量
     */
    private Long returnOrderCount;

    /**
     * 登录次数
     */
    private Long loginCount;

    /**
     * 关注数量
     */
    private Long attendCount;

    /**
     * 粉丝数量
     */
    private Long fansCount;

    /**
     * 收藏的商品数量
     */
    private Long collectProductCount;

    /**
     * 收藏的专题活动数量
     */
    private Long collectSubjectCount;

    /**
     * 收藏的评论数量
     */
    private Long collectCommentCount;

    /**
     * 邀请的朋友数量
     */
    private Long inviteFriendCount;

    /**
     * 删除标志（0代表存在 1代表删除）
     */
    @TableLogic
    private String delFlag;


}
