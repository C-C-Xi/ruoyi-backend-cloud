package org.dromara.member.domain.vo;

import org.dromara.member.domain.UmsMemberLoginLog;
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
 * 会员登录记录视图对象 ums_member_login_log
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = UmsMemberLoginLog.class)
public class UmsMemberLoginLogVo implements Serializable {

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
     * ip
     */
    @ExcelProperty(value = "ip")
    private String ip;

    /**
     * city
     */
    @ExcelProperty(value = "city")
    private String city;

    /**
     * 登录类型[1-web，2-app]
     */
    @ExcelProperty(value = "登录类型[1-web，2-app]")
    private Long loginType;


}
