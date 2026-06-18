package org.dromara.member.domain.vo;

import org.dromara.member.domain.UmsMemberLevel;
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
 * 会员等级视图对象 ums_member_level
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = UmsMemberLevel.class)
public class UmsMemberLevelVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ExcelProperty(value = "id")
    private Long id;

    /**
     * 等级名称
     */
    @ExcelProperty(value = "等级名称")
    private String name;

    /**
     * 等级需要的成长值
     */
    @ExcelProperty(value = "等级需要的成长值")
    private Long growthPoint;

    /**
     * 是否为默认等级[0->不是；1->是]
     */
    @ExcelProperty(value = "是否为默认等级[0->不是；1->是]")
    private Long defaultStatus;

    /**
     * 免运费标准
     */
    @ExcelProperty(value = "免运费标准")
    private Long freeFreightPoint;

    /**
     * 每次评价获取的成长值
     */
    @ExcelProperty(value = "每次评价获取的成长值")
    private Long commentGrowthPoint;

    /**
     * 是否有免邮特权
     */
    @ExcelProperty(value = "是否有免邮特权")
    private Long priviledgeFreeFreight;

    /**
     * 是否有会员价格特权
     */
    @ExcelProperty(value = "是否有会员价格特权")
    private Long priviledgeMemberPrice;

    /**
     * 是否有生日特权
     */
    @ExcelProperty(value = "是否有生日特权")
    private Long priviledgeBirthday;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String note;


}
