package org.dromara.member.domain.bo;

import org.dromara.member.domain.UmsMemberStatisticsInfo;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 会员统计信息业务对象 ums_member_statistics_info
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = UmsMemberStatisticsInfo.class, reverseConvertGenerate = false)
public class UmsMemberStatisticsInfoBo extends BaseEntity {

    /**
     * id
     */
    @NotNull(message = "id不能为空", groups = { EditGroup.class })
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


}
