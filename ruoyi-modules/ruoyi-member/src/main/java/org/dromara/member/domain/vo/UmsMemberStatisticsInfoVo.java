package org.dromara.member.domain.vo;

import org.dromara.member.domain.UmsMemberStatisticsInfo;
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
 * 会员统计信息视图对象 ums_member_statistics_info
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = UmsMemberStatisticsInfo.class)
public class UmsMemberStatisticsInfoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ExcelProperty(value = "id")
    private Long id;

    /**
     * 会员id
     */
    @ExcelProperty(value = "会员id")
    private Long memberId;

    /**
     * 累计消费金额
     */
    @ExcelProperty(value = "累计消费金额")
    private Long consumeAmount;

    /**
     * 累计优惠金额
     */
    @ExcelProperty(value = "累计优惠金额")
    private Long couponAmount;

    /**
     * 订单数量
     */
    @ExcelProperty(value = "订单数量")
    private Long orderCount;

    /**
     * 优惠券数量
     */
    @ExcelProperty(value = "优惠券数量")
    private Long couponCount;

    /**
     * 评价数
     */
    @ExcelProperty(value = "评价数")
    private Long commentCount;

    /**
     * 退货数量
     */
    @ExcelProperty(value = "退货数量")
    private Long returnOrderCount;

    /**
     * 登录次数
     */
    @ExcelProperty(value = "登录次数")
    private Long loginCount;

    /**
     * 关注数量
     */
    @ExcelProperty(value = "关注数量")
    private Long attendCount;

    /**
     * 粉丝数量
     */
    @ExcelProperty(value = "粉丝数量")
    private Long fansCount;

    /**
     * 收藏的商品数量
     */
    @ExcelProperty(value = "收藏的商品数量")
    private Long collectProductCount;

    /**
     * 收藏的专题活动数量
     */
    @ExcelProperty(value = "收藏的专题活动数量")
    private Long collectSubjectCount;

    /**
     * 收藏的评论数量
     */
    @ExcelProperty(value = "收藏的评论数量")
    private Long collectCommentCount;

    /**
     * 邀请的朋友数量
     */
    @ExcelProperty(value = "邀请的朋友数量")
    private Long inviteFriendCount;


}
