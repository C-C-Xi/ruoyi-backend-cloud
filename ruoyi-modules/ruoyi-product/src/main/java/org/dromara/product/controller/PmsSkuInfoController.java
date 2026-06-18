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
import org.dromara.product.domain.vo.PmsSkuInfoVo;
import org.dromara.product.domain.bo.PmsSkuInfoBo;
import org.dromara.product.service.IPmsSkuInfoService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * sku信息
 * 前端访问路由地址为:/product/skuInfo
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/skuInfo")
public class PmsSkuInfoController extends BaseController {

    private final IPmsSkuInfoService pmsSkuInfoService;

    /**
     * 查询sku信息列表
     */
    @SaCheckPermission("product:skuInfo:list")
    @GetMapping("/list")
    public TableDataInfo<PmsSkuInfoVo> list(PmsSkuInfoBo bo, PageQuery pageQuery) {
        return pmsSkuInfoService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出sku信息列表
     */
    @SaCheckPermission("product:skuInfo:export")
    @Log(title = "sku信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PmsSkuInfoBo bo, HttpServletResponse response) {
        List<PmsSkuInfoVo> list = pmsSkuInfoService.queryList(bo);
        ExcelUtil.exportExcel(list, "sku信息", PmsSkuInfoVo.class, response);
    }

    /**
     * 获取sku信息详细信息
     *
     * @param skuId 主键
     */
    @SaCheckPermission("product:skuInfo:query")
    @GetMapping("/{skuId}")
    public R<PmsSkuInfoVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("skuId") Long skuId) {
        return R.ok(pmsSkuInfoService.queryById(skuId));
    }

    /**
     * 新增sku信息
     */
    @SaCheckPermission("product:skuInfo:add")
    @Log(title = "sku信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PmsSkuInfoBo bo) {
        return toAjax(pmsSkuInfoService.insertByBo(bo));
    }

    /**
     * 修改sku信息
     */
    @SaCheckPermission("product:skuInfo:edit")
    @Log(title = "sku信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PmsSkuInfoBo bo) {
        return toAjax(pmsSkuInfoService.updateByBo(bo));
    }

    /**
     * 删除sku信息
     *
     * @param skuIds 主键串
     */
    @SaCheckPermission("product:skuInfo:remove")
    @Log(title = "sku信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{skuIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("skuIds") Long[] skuIds) {
        return toAjax(pmsSkuInfoService.deleteWithValidByIds(List.of(skuIds), true));
    }
}
