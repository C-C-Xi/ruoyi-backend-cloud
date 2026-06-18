package org.dromara.member.domain.bo;

import org.dromara.member.domain.UmsGrowthChangeHistory;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 成长值变化历史记录业务对象 ums_growth_change_history
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = UmsGrowthChangeHistory.class, reverseConvertGenerate = false)
public class UmsGrowthChangeHistoryBo extends BaseEntity {

    /**
     * id
     */
    @NotNull(message = "id不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * member_id
     */
    private Long memberId;

    /**
     * 改变的值（正负计数）
     */
    private Long changeCount;

    /**
     * 备注
     */
    private String note;

    /**
     * 积分来源[0-购物，1-管理员修改]
     */
    private Long sourceType;


}
