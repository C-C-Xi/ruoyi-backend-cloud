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
import org.dromara.product.domain.vo.PmsProductAttrValueVo;
import org.dromara.product.domain.bo.PmsProductAttrValueBo;
import org.dromara.product.service.IPmsProductAttrValueService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * spu属性值
 * 前端访问路由地址为:/product/productAttrValue
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/productAttrValue")
public class PmsProductAttrValueController extends BaseController {

    private final IPmsProductAttrValueService pmsProductAttrValueService;

    /**
     * 查询spu属性值列表
     */
    @SaCheckPermission("product:productAttrValue:list")
    @GetMapping("/list")
    public TableDataInfo<PmsProductAttrValueVo> list(PmsProductAttrValueBo bo, PageQuery pageQuery) {
        return pmsProductAttrValueService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出spu属性值列表
     */
    @SaCheckPermission("product:productAttrValue:export")
    @Log(title = "spu属性值", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PmsProductAttrValueBo bo, HttpServletResponse response) {
        List<PmsProductAttrValueVo> list = pmsProductAttrValueService.queryList(bo);
        ExcelUtil.exportExcel(list, "spu属性值", PmsProductAttrValueVo.class, response);
    }

    /**
     * 获取spu属性值详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("product:productAttrValue:query")
    @GetMapping("/{id}")
    public R<PmsProductAttrValueVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(pmsProductAttrValueService.queryById(id));
    }

    /**
     * 新增spu属性值
     */
    @SaCheckPermission("product:productAttrValue:add")
    @Log(title = "spu属性值", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PmsProductAttrValueBo bo) {
        return toAjax(pmsProductAttrValueService.insertByBo(bo));
    }

    /**
     * 修改spu属性值
     */
    @SaCheckPermission("product:productAttrValue:edit")
    @Log(title = "spu属性值", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PmsProductAttrValueBo bo) {
        return toAjax(pmsProductAttrValueService.updateByBo(bo));
    }

    /**
     * 删除spu属性值
     *
     * @param ids 主键串
     */
    @SaCheckPermission("product:productAttrValue:remove")
    @Log(title = "spu属性值", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(pmsProductAttrValueService.deleteWithValidByIds(List.of(ids), true));
    }
}
