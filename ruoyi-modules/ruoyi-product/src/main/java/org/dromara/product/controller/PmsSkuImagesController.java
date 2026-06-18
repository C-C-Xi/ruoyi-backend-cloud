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
import org.dromara.product.domain.vo.PmsSkuImagesVo;
import org.dromara.product.domain.bo.PmsSkuImagesBo;
import org.dromara.product.service.IPmsSkuImagesService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * sku图片
 * 前端访问路由地址为:/product/skuImages
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/skuImages")
public class PmsSkuImagesController extends BaseController {

    private final IPmsSkuImagesService pmsSkuImagesService;

    /**
     * 查询sku图片列表
     */
    @SaCheckPermission("product:skuImages:list")
    @GetMapping("/list")
    public TableDataInfo<PmsSkuImagesVo> list(PmsSkuImagesBo bo, PageQuery pageQuery) {
        return pmsSkuImagesService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出sku图片列表
     */
    @SaCheckPermission("product:skuImages:export")
    @Log(title = "sku图片", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PmsSkuImagesBo bo, HttpServletResponse response) {
        List<PmsSkuImagesVo> list = pmsSkuImagesService.queryList(bo);
        ExcelUtil.exportExcel(list, "sku图片", PmsSkuImagesVo.class, response);
    }

    /**
     * 获取sku图片详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("product:skuImages:query")
    @GetMapping("/{id}")
    public R<PmsSkuImagesVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(pmsSkuImagesService.queryById(id));
    }

    /**
     * 新增sku图片
     */
    @SaCheckPermission("product:skuImages:add")
    @Log(title = "sku图片", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PmsSkuImagesBo bo) {
        return toAjax(pmsSkuImagesService.insertByBo(bo));
    }

    /**
     * 修改sku图片
     */
    @SaCheckPermission("product:skuImages:edit")
    @Log(title = "sku图片", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PmsSkuImagesBo bo) {
        return toAjax(pmsSkuImagesService.updateByBo(bo));
    }

    /**
     * 删除sku图片
     *
     * @param ids 主键串
     */
    @SaCheckPermission("product:skuImages:remove")
    @Log(title = "sku图片", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(pmsSkuImagesService.deleteWithValidByIds(List.of(ids), true));
    }
}
