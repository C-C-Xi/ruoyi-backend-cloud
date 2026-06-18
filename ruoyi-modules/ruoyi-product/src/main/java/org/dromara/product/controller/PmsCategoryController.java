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
import org.dromara.product.domain.vo.PmsCategoryVo;
import org.dromara.product.domain.bo.PmsCategoryBo;
import org.dromara.product.service.IPmsCategoryService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 商品三级分类
 * 前端访问路由地址为:/product/category
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/category")
public class PmsCategoryController extends BaseController {

    private final IPmsCategoryService pmsCategoryService;

    /**
     * 查询商品三级分类列表
     */
    @SaCheckPermission("product:category:list")
    @GetMapping("/list")
    public TableDataInfo<PmsCategoryVo> list(PmsCategoryBo bo, PageQuery pageQuery) {
        return pmsCategoryService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出商品三级分类列表
     */
    @SaCheckPermission("product:category:export")
    @Log(title = "商品三级分类", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PmsCategoryBo bo, HttpServletResponse response) {
        List<PmsCategoryVo> list = pmsCategoryService.queryList(bo);
        ExcelUtil.exportExcel(list, "商品三级分类", PmsCategoryVo.class, response);
    }

    /**
     * 获取商品三级分类详细信息
     *
     * @param catId 主键
     */
    @SaCheckPermission("product:category:query")
    @GetMapping("/{catId}")
    public R<PmsCategoryVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("catId") Long catId) {
        return R.ok(pmsCategoryService.queryById(catId));
    }

    /**
     * 新增商品三级分类
     */
    @SaCheckPermission("product:category:add")
    @Log(title = "商品三级分类", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PmsCategoryBo bo) {
        return toAjax(pmsCategoryService.insertByBo(bo));
    }

    /**
     * 修改商品三级分类
     */
    @SaCheckPermission("product:category:edit")
    @Log(title = "商品三级分类", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PmsCategoryBo bo) {
        return toAjax(pmsCategoryService.updateByBo(bo));
    }

    /**
     * 删除商品三级分类
     *
     * @param catIds 主键串
     */
    @SaCheckPermission("product:category:remove")
    @Log(title = "商品三级分类", businessType = BusinessType.DELETE)
    @DeleteMapping("/{catIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("catIds") Long[] catIds) {
        return toAjax(pmsCategoryService.deleteWithValidByIds(List.of(catIds), true));
    }
}
