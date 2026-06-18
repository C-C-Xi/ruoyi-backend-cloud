package org.dromara.member.domain.bo;

import org.dromara.member.domain.UmsMemberCollectSubject;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 会员收藏的专题活动业务对象 ums_member_collect_subject
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = UmsMemberCollectSubject.class, reverseConvertGenerate = false)
public class UmsMemberCollectSubjectBo extends BaseEntity {

    /**
     * id
     */
    @NotNull(message = "id不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * subject_id
     */
    private Long subjectId;

    /**
     * subject_name
     */
    private String subjectName;

    /**
     * subject_img
     */
    private String subjectImg;

    /**
     * 活动url
     */
    private String subjectUrll;


}
