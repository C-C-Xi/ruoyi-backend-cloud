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
import org.dromara.product.domain.vo.PmsAttrAttrgroupRelationVo;
import org.dromara.product.domain.bo.PmsAttrAttrgroupRelationBo;
import org.dromara.product.service.IPmsAttrAttrgroupRelationService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 属性&属性分组关联
 * 前端访问路由地址为:/product/attrAttrgroupRelation
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/attrAttrgroupRelation")
public class PmsAttrAttrgroupRelationController extends BaseController {

    private final IPmsAttrAttrgroupRelationService pmsAttrAttrgroupRelationService;

    /**
     * 查询属性&属性分组关联列表
     */
    @SaCheckPermission("product:attrAttrgroupRelation:list")
    @GetMapping("/list")
    public TableDataInfo<PmsAttrAttrgroupRelationVo> list(PmsAttrAttrgroupRelationBo bo, PageQuery pageQuery) {
        return pmsAttrAttrgroupRelationService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出属性&属性分组关联列表
     */
    @SaCheckPermission("product:attrAttrgroupRelation:export")
    @Log(title = "属性&属性分组关联", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PmsAttrAttrgroupRelationBo bo, HttpServletResponse response) {
        List<PmsAttrAttrgroupRelationVo> list = pmsAttrAttrgroupRelationService.queryList(bo);
        ExcelUtil.exportExcel(list, "属性&属性分组关联", PmsAttrAttrgroupRelationVo.class, response);
    }

    /**
     * 获取属性&属性分组关联详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("product:attrAttrgroupRelation:query")
    @GetMapping("/{id}")
    public R<PmsAttrAttrgroupRelationVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(pmsAttrAttrgroupRelationService.queryById(id));
    }

    /**
     * 新增属性&属性分组关联
     */
    @SaCheckPermission("product:attrAttrgroupRelation:add")
    @Log(title = "属性&属性分组关联", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PmsAttrAttrgroupRelationBo bo) {
        return toAjax(pmsAttrAttrgroupRelationService.insertByBo(bo));
    }

    /**
     * 修改属性&属性分组关联
     */
    @SaCheckPermission("product:attrAttrgroupRelation:edit")
    @Log(title = "属性&属性分组关联", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PmsAttrAttrgroupRelationBo bo) {
        return toAjax(pmsAttrAttrgroupRelationService.updateByBo(bo));
    }

    /**
     * 删除属性&属性分组关联
     *
     * @param ids 主键串
     */
    @SaCheckPermission("product:attrAttrgroupRelation:remove")
    @Log(title = "属性&属性分组关联", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(pmsAttrAttrgroupRelationService.deleteWithValidByIds(List.of(ids), true));
    }
}
