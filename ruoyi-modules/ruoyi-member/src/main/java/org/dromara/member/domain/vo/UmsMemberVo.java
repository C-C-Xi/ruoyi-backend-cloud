package org.dromara.member.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.member.domain.UmsMember;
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
 * 会员视图对象 ums_member
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = UmsMember.class)
public class UmsMemberVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ExcelProperty(value = "id")
    private Long id;

    /**
     * 会员等级id
     */
    @ExcelProperty(value = "会员等级id")
    private Long levelId;

    /**
     * 用户名
     */
    @ExcelProperty(value = "用户名")
    private String username;

    /**
     * 密码
     */
    @ExcelProperty(value = "密码")
    private String password;

    /**
     * 昵称
     */
    @ExcelProperty(value = "昵称")
    private String nickname;

    /**
     * 手机号码
     */
    @ExcelProperty(value = "手机号码")
    private String mobile;

    /**
     * 邮箱
     */
    @ExcelProperty(value = "邮箱")
    private String email;

    /**
     * 头像
     */
    @ExcelProperty(value = "头像")
    private String header;

    /**
     * 性别
     */
    @ExcelProperty(value = "性别")
    private Long gender;

    /**
     * 生日
     */
    @ExcelProperty(value = "生日")
    private Date birth;

    /**
     * 所在城市
     */
    @ExcelProperty(value = "所在城市")
    private String city;

    /**
     * 职业
     */
    @ExcelProperty(value = "职业")
    private String job;

    /**
     * 个性签名
     */
    @ExcelProperty(value = "个性签名")
    private String sign;

    /**
     * 用户来源
     */
    @ExcelProperty(value = "用户来源")
    private Long sourceType;

    /**
     * 积分
     */
    @ExcelProperty(value = "积分")
    private Long integration;

    /**
     * 成长值
     */
    @ExcelProperty(value = "成长值")
    private Long growth;

    /**
     * 启用状态
     */
    @ExcelProperty(value = "启用状态")
    private Long status;


}
