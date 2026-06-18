package org.dromara.product.domain.vo;

import org.dromara.product.domain.PmsSpuImages;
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
 * spu图片视图对象 pms_spu_images
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PmsSpuImages.class)
public class PmsSpuImagesVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ExcelProperty(value = "id")
    private Long id;

    /**
     * spu_id
     */
    @ExcelProperty(value = "spu_id")
    private Long spuId;

    /**
     * 图片名
     */
    @ExcelProperty(value = "图片名")
    private String imgName;

    /**
     * 图片地址
     */
    @ExcelProperty(value = "图片地址")
    private String imgUrl;

    /**
     * 顺序
     */
    @ExcelProperty(value = "顺序")
    private Long imgSort;

    /**
     * 是否默认图
     */
    @ExcelProperty(value = "是否默认图")
    private Long defaultImg;


}
