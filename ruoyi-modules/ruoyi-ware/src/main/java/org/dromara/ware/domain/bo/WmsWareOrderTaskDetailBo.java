package org.dromara.ware.domain.bo;

import org.dromara.ware.domain.WmsWareOrderTaskDetail;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 库存工作单业务对象 wms_ware_order_task_detail
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = WmsWareOrderTaskDetail.class, reverseConvertGenerate = false)
public class WmsWareOrderTaskDetailBo extends BaseEntity {

    /**
     * id
     */
    @NotNull(message = "id不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * sku_id
     */
    private Long skuId;

    /**
     * sku_name
     */
    private String skuName;

    /**
     * 购买个数
     */
    private Long skuNum;

    /**
     * 工作单id
     */
    private Long taskId;


}
