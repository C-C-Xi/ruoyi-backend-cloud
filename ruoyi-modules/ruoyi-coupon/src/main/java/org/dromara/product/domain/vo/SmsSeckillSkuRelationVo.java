package org.dromara.product.domain.vo;

import org.dromara.product.domain.SmsSeckillSkuRelation;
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
 * 秒杀活动商品关联视图对象 sms_seckill_sku_relation
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SmsSeckillSkuRelation.class)
public class SmsSeckillSkuRelationVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ExcelProperty(value = "id")
    private Long id;

    /**
     * 活动id
     */
    @ExcelProperty(value = "活动id")
    private Long promotionId;

    /**
     * 活动场次id
     */
    @ExcelProperty(value = "活动场次id")
    private Long promotionSessionId;

    /**
     * 商品id
     */
    @ExcelProperty(value = "商品id")
    private Long skuId;

    /**
     * 秒杀价格
     */
    @ExcelProperty(value = "秒杀价格")
    private Long seckillPrice;

    /**
     * 秒杀总量
     */
    @ExcelProperty(value = "秒杀总量")
    private Long seckillCount;

    /**
     * 每人限购数量
     */
    @ExcelProperty(value = "每人限购数量")
    private Long seckillLimit;

    /**
     * 排序
     */
    @ExcelProperty(value = "排序")
    private Long seckillSort;


}
