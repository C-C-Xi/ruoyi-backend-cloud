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
import org.dromara.product.domain.vo.SmsSkuFullReductionVo;
import org.dromara.product.domain.bo.SmsSkuFullReductionBo;
import org.dromara.product.service.ISmsSkuFullReductionService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 商品满减信息
 * 前端访问路由地址为:/product/skuFullReduction
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/skuFullReduction")
public class SmsSkuFullReductionController extends BaseController {

    private final ISmsSkuFullReductionService smsSkuFullReductionService;

    /**
     * 查询商品满减信息列表
     */
    @SaCheckPermission("product:skuFullReduction:list")
    @GetMapping("/list")
    public TableDataInfo<SmsSkuFullReductionVo> list(SmsSkuFullReductionBo bo, PageQuery pageQuery) {
        return smsSkuFullReductionService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出商品满减信息列表
     */
    @SaCheckPermission("product:skuFullReduction:export")
    @Log(title = "商品满减信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(SmsSkuFullReductionBo bo, HttpServletResponse response) {
        List<SmsSkuFullReductionVo> list = smsSkuFullReductionService.queryList(bo);
        ExcelUtil.exportExcel(list, "商品满减信息", SmsSkuFullReductionVo.class, response);
    }

    /**
     * 获取商品满减信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("product:skuFullReduction:query")
    @GetMapping("/{id}")
    public R<SmsSkuFullReductionVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(smsSkuFullReductionService.queryById(id));
    }

    /**
     * 新增商品满减信息
     */
    @SaCheckPermission("product:skuFullReduction:add")
    @Log(title = "商品满减信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody SmsSkuFullReductionBo bo) {
        return toAjax(smsSkuFullReductionService.insertByBo(bo));
    }

    /**
     * 修改商品满减信息
     */
    @SaCheckPermission("product:skuFullReduction:edit")
    @Log(title = "商品满减信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SmsSkuFullReductionBo bo) {
        return toAjax(smsSkuFullReductionService.updateByBo(bo));
    }

    /**
     * 删除商品满减信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("product:skuFullReduction:remove")
    @Log(title = "商品满减信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(smsSkuFullReductionService.deleteWithValidByIds(List.of(ids), true));
    }
}
