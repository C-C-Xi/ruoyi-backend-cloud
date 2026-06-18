package org.dromara.product.domain.bo;

import org.dromara.product.domain.SmsHomeSubject;
import org.dromara.common.mybatis.core.domain.BaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

/**
 * 首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】业务对象 sms_home_subject
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = SmsHomeSubject.class, reverseConvertGenerate = false)
public class SmsHomeSubjectBo extends BaseEntity {

    /**
     * id
     */
    @NotNull(message = "id不能为空", groups = { EditGroup.class })
    private Long id;

    /**
     * 专题名字
     */
    private String name;

    /**
     * 专题标题
     */
    private String title;

    /**
     * 专题副标题
     */
    private String subTitle;

    /**
     * 显示状态
     */
    private Long status;

    /**
     * 详情连接
     */
    private String url;

    /**
     * 排序
     */
    private Long sort;

    /**
     * 专题图片地址
     */
    private String img;


}
