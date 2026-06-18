package org.dromara.product.domain.vo;

import org.dromara.product.domain.SmsCouponSpuCategoryRelation;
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
 * 优惠券分类关联视图对象 sms_coupon_spu_category_relation
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SmsCouponSpuCategoryRelation.class)
public class SmsCouponSpuCategoryRelationVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ExcelProperty(value = "id")
    private Long id;

    /**
     * 优惠券id
     */
    @ExcelProperty(value = "优惠券id")
    private Long couponId;

    /**
     * 产品分类id
     */
    @ExcelProperty(value = "产品分类id")
    private Long categoryId;

    /**
     * 产品分类名称
     */
    @ExcelProperty(value = "产品分类名称")
    private String categoryName;


}
