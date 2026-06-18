package org.dromara.product.domain.bo;

import org.dromara.product.domain.PmsSpuInfoDesc;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * spu信息介绍业务对象 pms_spu_info_desc
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = PmsSpuInfoDesc.class, reverseConvertGenerate = false)
public class PmsSpuInfoDescBo extends BaseEntity {

    /**
     * 商品id
     */
    @NotNull(message = "商品id不能为空", groups = { EditGroup.class })
    private Long spuId;

    /**
     * 商品介绍
     */
    private String decript;


}
