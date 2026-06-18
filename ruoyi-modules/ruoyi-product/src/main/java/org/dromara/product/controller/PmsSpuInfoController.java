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
import org.dromara.product.domain.vo.PmsSpuInfoVo;
import org.dromara.product.domain.bo.PmsSpuInfoBo;
import org.dromara.product.service.IPmsSpuInfoService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * spu信息
 * 前端访问路由地址为:/product/spuInfo
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/spuInfo")
public class PmsSpuInfoController extends BaseController {

    private final IPmsSpuInfoService pmsSpuInfoService;

    /**
     * 查询spu信息列表
     */
    @SaCheckPermission("product:spuInfo:list")
    @GetMapping("/list")
    public TableDataInfo<PmsSpuInfoVo> list(PmsSpuInfoBo bo, PageQuery pageQuery) {
        return pmsSpuInfoService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出spu信息列表
     */
    @SaCheckPermission("product:spuInfo:export")
    @Log(title = "spu信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PmsSpuInfoBo bo, HttpServletResponse response) {
        List<PmsSpuInfoVo> list = pmsSpuInfoService.queryList(bo);
        ExcelUtil.exportExcel(list, "spu信息", PmsSpuInfoVo.class, response);
    }

    /**
     * 获取spu信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("product:spuInfo:query")
    @GetMapping("/{id}")
    public R<PmsSpuInfoVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(pmsSpuInfoService.queryById(id));
    }

    /**
     * 新增spu信息
     */
    @SaCheckPermission("product:spuInfo:add")
    @Log(title = "spu信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PmsSpuInfoBo bo) {
        return toAjax(pmsSpuInfoService.insertByBo(bo));
    }

    /**
     * 修改spu信息
     */
    @SaCheckPermission("product:spuInfo:edit")
    @Log(title = "spu信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PmsSpuInfoBo bo) {
        return toAjax(pmsSpuInfoService.updateByBo(bo));
    }

    /**
     * 删除spu信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("product:spuInfo:remove")
    @Log(title = "spu信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(pmsSpuInfoService.deleteWithValidByIds(List.of(ids), true));
    }
}
