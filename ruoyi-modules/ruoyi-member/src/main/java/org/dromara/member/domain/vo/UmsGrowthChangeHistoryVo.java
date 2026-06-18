package org.dromara.member.domain.vo;

import org.dromara.member.domain.UmsGrowthChangeHistory;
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
 * 成长值变化历史记录视图对象 ums_growth_change_history
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = UmsGrowthChangeHistory.class)
public class UmsGrowthChangeHistoryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ExcelProperty(value = "id")
    private Long id;

    /**
     * member_id
     */
    @ExcelProperty(value = "member_id")
    private Long memberId;

    /**
     * 改变的值（正负计数）
     */
    @ExcelProperty(value = "改变的值", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "正=负计数")
    private Long changeCount;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String note;

    /**
     * 积分来源[0-购物，1-管理员修改]
     */
    @ExcelProperty(value = "积分来源[0-购物，1-管理员修改]")
    private Long sourceType;


}
