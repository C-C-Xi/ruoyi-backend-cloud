package org.dromara.member.domain.bo;

import org.dromara.member.domain.UmsMemberLevel;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 会员等级业务对象 ums_member_level
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = UmsMemberLevel.class, reverseConvertGenerate = false)
public class UmsMemberLevelBo extends BaseEntity {

    /**
     * id
     */
    @NotNull(message = "id不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 等级名称
     */
    private String name;

    /**
     * 等级需要的成长值
     */
    private Long growthPoint;

    /**
     * 是否为默认等级[0->不是；1->是]
     */
    private Long defaultStatus;

    /**
     * 免运费标准
     */
    private Long freeFreightPoint;

    /**
     * 每次评价获取的成长值
     */
    private Long commentGrowthPoint;

    /**
     * 是否有免邮特权
     */
    private Long priviledgeFreeFreight;

    /**
     * 是否有会员价格特权
     */
    private Long priviledgeMemberPrice;

    /**
     * 是否有生日特权
     */
    private Long priviledgeBirthday;

    /**
     * 备注
     */
    private String note;


}
