package org.dromara.product.domain.vo;

import org.dromara.product.domain.PmsCategoryBrandRelation;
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
 * 品牌分类关联视图对象 pms_category_brand_relation
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PmsCategoryBrandRelation.class)
public class PmsCategoryBrandRelationVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 
     */
    @ExcelProperty(value = "")
    private Long id;

    /**
     * 品牌id
     */
    @ExcelProperty(value = "品牌id")
    private Long brandId;

    /**
     * 分类id
     */
    @ExcelProperty(value = "分类id")
    private Long catelogId;

    /**
     * 
     */
    @ExcelProperty(value = "")
    private String brandName;

    /**
     * 
     */
    @ExcelProperty(value = "")
    private String catelogName;


}
