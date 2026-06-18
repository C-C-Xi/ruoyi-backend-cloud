package org.dromara.ware.domain.bo;

import org.dromara.ware.domain.WmsPurchase;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 采购信息业务对象 wms_purchase
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = WmsPurchase.class, reverseConvertGenerate = false)
public class WmsPurchaseBo extends BaseEntity {

    /**
     * 采购单id
     */
    @NotNull(message = "采购单id不能为空", groups = { EditGroup.class })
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
