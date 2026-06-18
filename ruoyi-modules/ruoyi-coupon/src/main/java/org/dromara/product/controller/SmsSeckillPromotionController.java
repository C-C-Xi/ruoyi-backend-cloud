package org.dromara.product.controller;

import java.util.List;

import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;
import org.dromara.common.idempotent.annotation.RepeatSubmit;
import org.dromara.common.log.annotation.Log;
import org.dromara.common.web.core.BaseController;
import org.dromara.common.mybatis.core.page.PageQuery;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.log.enums.BusinessType;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.product.domain.vo.SmsSeckillPromotionVo;
import org.dromara.product.domain.bo.SmsSeckillPromotionBo;
import org.dromara.product.service.ISmsSeckillPromotionService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 秒杀活动
 * 前端访问路由地址为:/product/seckillPromotion
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/seckillPromotion")
public class SmsSeckillPromotionController extends BaseController {

    private final ISmsSeckillPromotionService smsSeckillPromotionService;

    /**
     * 查询秒杀活动列表
     */
    @SaCheckPermission("product:seckillPromotion:list")
    @GetMapping("/list")
    public TableDataInfo<SmsSeckillPromotionVo> list(SmsSeckillPromotionBo bo, PageQuery pageQuery) {
        return smsSeckillPromotionService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出秒杀活动列表
     */
    @SaCheckPermission("product:seckillPromotion:export")
    @Log(title = "秒杀活动", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(SmsSeckillPromotionBo bo, HttpServletResponse response) {
        List<SmsSeckillPromotionVo> list = smsSeckillPromotionService.queryList(bo);
        ExcelUtil.exportExcel(list, "秒杀活动", SmsSeckillPromotionVo.class, response);
    }

    /**
     * 获取秒杀活动详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("product:seckillPromotion:query")
    @GetMapping("/{id}")
    public R<SmsSeckillPromotionVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(smsSeckillPromotionService.queryById(id));
    }

    /**
     * 新增秒杀活动
     */
    @SaCheckPermission("product:seckillPromotion:add")
    @Log(title = "秒杀活动", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody SmsSeckillPromotionBo bo) {
        return toAjax(smsSeckillPromotionService.insertByBo(bo));
    }

    /**
     * 修改秒杀活动
     */
    @SaCheckPermission("product:seckillPromotion:edit")
    @Log(title = "秒杀活动", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SmsSeckillPromotionBo bo) {
        return toAjax(smsSeckillPromotionService.updateByBo(bo));
    }

    /**
     * 删除秒杀活动
     *
     * @param ids 主键串
     */
    @SaCheckPermission("product:seckillPromotion:remove")
    @Log(title = "秒杀活动", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(smsSeckillPromotionService.deleteWithValidByIds(List.of(ids), true));
    }
}
