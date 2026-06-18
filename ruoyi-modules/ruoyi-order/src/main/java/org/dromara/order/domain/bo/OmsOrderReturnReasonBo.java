package org.dromara.order.domain.bo;

import org.dromara.order.domain.OmsOrderReturnReason;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 退货原因业务对象 oms_order_return_reason
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = OmsOrderReturnReason.class, reverseConvertGenerate = false)
public class OmsOrderReturnReasonBo extends BaseEntity {

    /**
     * id
     */
    @NotNull(message = "id不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 退货原因名
     */
    private String name;

    /**
     * 排序
     */
    private Long sort;

    /**
     * 启用状态
     */
    private Long status;


}
