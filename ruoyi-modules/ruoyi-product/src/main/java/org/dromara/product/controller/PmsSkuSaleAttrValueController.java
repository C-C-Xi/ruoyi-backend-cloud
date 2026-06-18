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
import org.dromara.product.domain.vo.PmsSkuSaleAttrValueVo;
import org.dromara.product.domain.bo.PmsSkuSaleAttrValueBo;
import org.dromara.product.service.IPmsSkuSaleAttrValueService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * sku销售属性&值
 * 前端访问路由地址为:/product/skuSaleAttrValue
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/skuSaleAttrValue")
public class PmsSkuSaleAttrValueController extends BaseController {

    private final IPmsSkuSaleAttrValueService pmsSkuSaleAttrValueService;

    /**
     * 查询sku销售属性&值列表
     */
    @SaCheckPermission("product:skuSaleAttrValue:list")
    @GetMapping("/list")
    public TableDataInfo<PmsSkuSaleAttrValueVo> list(PmsSkuSaleAttrValueBo bo, PageQuery pageQuery) {
        return pmsSkuSaleAttrValueService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出sku销售属性&值列表
     */
    @SaCheckPermission("product:skuSaleAttrValue:export")
    @Log(title = "sku销售属性&值", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PmsSkuSaleAttrValueBo bo, HttpServletResponse response) {
        List<PmsSkuSaleAttrValueVo> list = pmsSkuSaleAttrValueService.queryList(bo);
        ExcelUtil.exportExcel(list, "sku销售属性&值", PmsSkuSaleAttrValueVo.class, response);
    }

    /**
     * 获取sku销售属性&值详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("product:skuSaleAttrValue:query")
    @GetMapping("/{id}")
    public R<PmsSkuSaleAttrValueVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(pmsSkuSaleAttrValueService.queryById(id));
    }

    /**
     * 新增sku销售属性&值
     */
    @SaCheckPermission("product:skuSaleAttrValue:add")
    @Log(title = "sku销售属性&值", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PmsSkuSaleAttrValueBo bo) {
        return toAjax(pmsSkuSaleAttrValueService.insertByBo(bo));
    }

    /**
     * 修改sku销售属性&值
     */
    @SaCheckPermission("product:skuSaleAttrValue:edit")
    @Log(title = "sku销售属性&值", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PmsSkuSaleAttrValueBo bo) {
        return toAjax(pmsSkuSaleAttrValueService.updateByBo(bo));
    }

    /**
     * 删除sku销售属性&值
     *
     * @param ids 主键串
     */
    @SaCheckPermission("product:skuSaleAttrValue:remove")
    @Log(title = "sku销售属性&值", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(pmsSkuSaleAttrValueService.deleteWithValidByIds(List.of(ids), true));
    }
}
