package org.dromara.product.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 商品满减信息对象 sms_sku_full_reduction
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sms_sku_full_reduction")
public class SmsSkuFullReduction extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id")
    private Long id;

    /**
     * spu_id
     */
    private Long skuId;

    /**
     * 满多少
     */
    private Long fullPrice;

    /**
     * 减多少
     */
    private Long reducePrice;

    /**
     * 是否参与其他优惠
     */
    private Long addOther;

    /**
     * 删除标志（0代表存在 1代表删除）
     */
    @TableLogic
    private String delFlag;


}
