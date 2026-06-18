package org.dromara.member.domain.vo;

import org.dromara.member.domain.UmsMemberReceiveAddress;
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
 * 会员收货地址视图对象 ums_member_receive_address
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = UmsMemberReceiveAddress.class)
public class UmsMemberReceiveAddressVo implements Serializable {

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
     * 收货人姓名
     */
    @ExcelProperty(value = "收货人姓名")
    private String name;

    /**
     * 电话
     */
    @ExcelProperty(value = "电话")
    private String phone;

    /**
     * 邮政编码
     */
    @ExcelProperty(value = "邮政编码")
    private String postCode;

    /**
     * 省份/直辖市
     */
    @ExcelProperty(value = "省份/直辖市")
    private String province;

    /**
     * 城市
     */
    @ExcelProperty(value = "城市")
    private String city;

    /**
     * 区
     */
    @ExcelProperty(value = "区")
    private String region;

    /**
     * 详细地址(街道)
     */
    @ExcelProperty(value = "详细地址(街道)")
    private String detailAddress;

    /**
     * 省市区代码
     */
    @ExcelProperty(value = "省市区代码")
    private String areacode;

    /**
     * 是否默认
     */
    @ExcelProperty(value = "是否默认")
    private Long defaultStatus;


}
