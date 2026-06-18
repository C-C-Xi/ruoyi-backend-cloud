package org.dromara.order.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 订单项信息对象 oms_order_item
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("oms_order_item")
public class OmsOrderItem extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id")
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

    /**
     * 删除标志（0代表存在 1代表删除）
     */
    @TableLogic
    private String delFlag;


}
