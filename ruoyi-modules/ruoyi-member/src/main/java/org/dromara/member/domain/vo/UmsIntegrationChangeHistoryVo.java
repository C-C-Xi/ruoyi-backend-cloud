package org.dromara.member.domain.vo;

import org.dromara.member.domain.UmsIntegrationChangeHistory;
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
 * 积分变化历史记录视图对象 ums_integration_change_history
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = UmsIntegrationChangeHistory.class)
public class UmsIntegrationChangeHistoryVo implements Serializable {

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
     * 变化的值
     */
    @ExcelProperty(value = "变化的值")
    private Long changeCount;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    private String note;

    /**
     * 来源[0->购物；1->管理员修改;2->活动]
     */
    @ExcelProperty(value = "来源[0->购物；1->管理员修改;2->活动]")
    private Long sourceTyoe;


}
