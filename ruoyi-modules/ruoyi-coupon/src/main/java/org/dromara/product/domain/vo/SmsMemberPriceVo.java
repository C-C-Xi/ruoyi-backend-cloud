package org.dromara.product.domain.vo;

import org.dromara.product.domain.SmsMemberPrice;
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
 * 商品会员价格视图对象 sms_member_price
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SmsMemberPrice.class)
public class SmsMemberPriceVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ExcelProperty(value = "id")
    private Long id;

    /**
     * sku_id
     */
    @ExcelProperty(value = "sku_id")
    private Long skuId;

    /**
     * 会员等级id
     */
    @ExcelProperty(value = "会员等级id")
    private Long memberLevelId;

    /**
     * 会员等级名
     */
    @ExcelProperty(value = "会员等级名")
    private String memberLevelName;

    /**
     * 会员对应价格
     */
    @ExcelProperty(value = "会员对应价格")
    private Long memberPrice;

    /**
     * 可否叠加其他优惠[0-不可叠加优惠，1-可叠加]
     */
    @ExcelProperty(value = "可否叠加其他优惠[0-不可叠加优惠，1-可叠加]")
    private Long addOther;


}
