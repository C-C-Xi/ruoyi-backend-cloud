package org.dromara.ware.domain;

import org.dromara.common.mybatis.core.domain.BaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 采购信息对象 wms_purchase
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("wms_purchase")
public class WmsPurchase extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 采购单id
     */
    @TableId(value = "id")
    private Long id;

    /**
     * 采购人id
     */
    private Long assigneeId;

    /**
     * 采购人名
     */
    private String assigneeName;

    /**
     * 联系方式
     */
    private String phone;

    /**
     * 优先级
     */
    private Long priority;

    /**
     * 状态
     */
    private Long status;

    /**
     * 仓库id
     */
    private Long wareId;

    /**
     * 总金额
     */
    private Long amount;


}
