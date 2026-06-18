package org.dromara.product.domain.vo;

import org.dromara.product.domain.PmsSpuInfoDesc;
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
 * spu信息介绍视图对象 pms_spu_info_desc
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PmsSpuInfoDesc.class)
public class PmsSpuInfoDescVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 商品id
     */
    @ExcelProperty(value = "商品id")
    private Long spuId;

    /**
     * 商品介绍
     */
    @ExcelProperty(value = "商品介绍")
    private String decript;


}
