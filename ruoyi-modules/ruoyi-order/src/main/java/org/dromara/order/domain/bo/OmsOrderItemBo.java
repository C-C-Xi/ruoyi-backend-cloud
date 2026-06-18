package org.dromara.order.domain.bo;

import org.dromara.order.domain.OmsOrderItem;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 订单项信息业务对象 oms_order_item
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = OmsOrderItem.class, reverseConvertGenerate = false)
public class OmsOrderItemBo extends BaseEntity {

    /**
     * id
     */
    @NotNull(message = "id不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * order_id
     */
    private Long orderId;

    /**
     * order_sn
     */
    private String orderSn;

    /**
     * spu_id
     */
    private Long spuId;

    /**
     * spu_name
     */
    private String spuName;

    /**
     * spu_pic
     */
    private String spuPic;

    /**
     * 品牌
     */
    private String spuBrand;

    /**
     * 商品分类id
     */
    private Long categoryId;

    /**
     * 商品sku编号
     */
    private Long skuId;

    /**
     * 商品sku名字
     */
    private String skuName;

    /**
     * 商品sku图片
     */
    private String skuPic;

    /**
     * 商品sku价格
     */
    private Long skuPrice;

    /**
     * 商品购买的数量
     */
    private Long skuQuantity;

    /**
     * 商品销售属性组合（JSON）
     */
    private String skuAttrsVals;

    /**
     * 商品促销分解金额
     */
    private Long promotionAmount;

    /**
     * 优惠券优惠分解金额
     */
    private Long couponAmount;

    /**
     * 积分优惠分解金额
     */
    private Long integrationAmount;

    /**
     * 该商品经过优惠后的分解金额
     */
    private Long realAmount;

    /**
     * 赠送积分
     */
    private Long giftIntegration;

    /**
     * 赠送成长值
     */
    private Long giftGrowth;


}
