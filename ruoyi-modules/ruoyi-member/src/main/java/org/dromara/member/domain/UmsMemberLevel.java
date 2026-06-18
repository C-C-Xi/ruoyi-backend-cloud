package org.dromara.member.domain;

import org.dromara.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 会员等级对象 ums_member_level
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("ums_member_level")
public class UmsMemberLevel extends TenantEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id")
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

    /**
     * 删除标志（0代表存在 1代表删除）
     */
    @TableLogic
    private String delFlag;


}
