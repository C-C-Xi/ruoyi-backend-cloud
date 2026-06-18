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
import org.dromara.product.domain.vo.PmsCategoryBrandRelationVo;
import org.dromara.product.domain.bo.PmsCategoryBrandRelationBo;
import org.dromara.product.service.IPmsCategoryBrandRelationService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 品牌分类关联
 * 前端访问路由地址为:/product/categoryBrandRelation
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/categoryBrandRelation")
public class PmsCategoryBrandRelationController extends BaseController {

    private final IPmsCategoryBrandRelationService pmsCategoryBrandRelationService;

    /**
     * 查询品牌分类关联列表
     */
    @SaCheckPermission("product:categoryBrandRelation:list")
    @GetMapping("/list")
    public TableDataInfo<PmsCategoryBrandRelationVo> list(PmsCategoryBrandRelationBo bo, PageQuery pageQuery) {
        return pmsCategoryBrandRelationService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出品牌分类关联列表
     */
    @SaCheckPermission("product:categoryBrandRelation:export")
    @Log(title = "品牌分类关联", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PmsCategoryBrandRelationBo bo, HttpServletResponse response) {
        List<PmsCategoryBrandRelationVo> list = pmsCategoryBrandRelationService.queryList(bo);
        ExcelUtil.exportExcel(list, "品牌分类关联", PmsCategoryBrandRelationVo.class, response);
    }

    /**
     * 获取品牌分类关联详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("product:categoryBrandRelation:query")
    @GetMapping("/{id}")
    public R<PmsCategoryBrandRelationVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(pmsCategoryBrandRelationService.queryById(id));
    }

    /**
     * 新增品牌分类关联
     */
    @SaCheckPermission("product:categoryBrandRelation:add")
    @Log(title = "品牌分类关联", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PmsCategoryBrandRelationBo bo) {
        return toAjax(pmsCategoryBrandRelationService.insertByBo(bo));
    }

    /**
     * 修改品牌分类关联
     */
    @SaCheckPermission("product:categoryBrandRelation:edit")
    @Log(title = "品牌分类关联", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PmsCategoryBrandRelationBo bo) {
        return toAjax(pmsCategoryBrandRelationService.updateByBo(bo));
    }

    /**
     * 删除品牌分类关联
     *
     * @param ids 主键串
     */
    @SaCheckPermission("product:categoryBrandRelation:remove")
    @Log(title = "品牌分类关联", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(pmsCategoryBrandRelationService.deleteWithValidByIds(List.of(ids), true));
    }
}
