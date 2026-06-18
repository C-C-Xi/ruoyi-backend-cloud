package org.dromara.product.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.product.domain.SmsSeckillSession;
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
 * 秒杀活动场次视图对象 sms_seckill_session
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = SmsSeckillSession.class)
public class SmsSeckillSessionVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ExcelProperty(value = "id")
    private Long id;

    /**
     * 场次名称
     */
    @ExcelProperty(value = "场次名称")
    private String name;

    /**
     * 每日开始时间
     */
    @ExcelProperty(value = "每日开始时间")
    private Date startTime;

    /**
     * 每日结束时间
     */
    @ExcelProperty(value = "每日结束时间")
    private Date endTime;

    /**
     * 启用状态
     */
    @ExcelProperty(value = "启用状态")
    private Long status;


}
