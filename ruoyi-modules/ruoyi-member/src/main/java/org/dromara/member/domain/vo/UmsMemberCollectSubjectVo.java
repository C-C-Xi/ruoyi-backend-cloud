package org.dromara.member.domain.vo;

import org.dromara.member.domain.UmsMemberCollectSubject;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 会员收藏的专题活动视图对象 ums_member_collect_subject
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = UmsMemberCollectSubject.class)
public class UmsMemberCollectSubjectVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ExcelProperty(value = "id")
    private Long id;

    /**
     * subject_id
     */
    @ExcelProperty(value = "subject_id")
    private Long subjectId;

    /**
     * subject_name
     */
    @ExcelProperty(value = "subject_name")
    private String subjectName;

    /**
     * subject_img
     */
    @ExcelProperty(value = "subject_img")
    private String subjectImg;

    /**
     * 活动url
     */
    @ExcelProperty(value = "活动url")
    private String subjectUrll;


}
