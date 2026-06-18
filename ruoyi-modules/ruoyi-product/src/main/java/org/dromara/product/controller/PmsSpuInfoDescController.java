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
import org.dromara.product.domain.vo.PmsSpuInfoDescVo;
import org.dromara.product.domain.bo.PmsSpuInfoDescBo;
import org.dromara.product.service.IPmsSpuInfoDescService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * spu信息介绍
 * 前端访问路由地址为:/product/spuInfoDesc
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/spuInfoDesc")
public class PmsSpuInfoDescController extends BaseController {

    private final IPmsSpuInfoDescService pmsSpuInfoDescService;

    /**
     * 查询spu信息介绍列表
     */
    @SaCheckPermission("product:spuInfoDesc:list")
    @GetMapping("/list")
    public TableDataInfo<PmsSpuInfoDescVo> list(PmsSpuInfoDescBo bo, PageQuery pageQuery) {
        return pmsSpuInfoDescService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出spu信息介绍列表
     */
    @SaCheckPermission("product:spuInfoDesc:export")
    @Log(title = "spu信息介绍", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PmsSpuInfoDescBo bo, HttpServletResponse response) {
        List<PmsSpuInfoDescVo> list = pmsSpuInfoDescService.queryList(bo);
        ExcelUtil.exportExcel(list, "spu信息介绍", PmsSpuInfoDescVo.class, response);
    }

    /**
     * 获取spu信息介绍详细信息
     *
     * @param spuId 主键
     */
    @SaCheckPermission("product:spuInfoDesc:query")
    @GetMapping("/{spuId}")
    public R<PmsSpuInfoDescVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("spuId") Long spuId) {
        return R.ok(pmsSpuInfoDescService.queryById(spuId));
    }

    /**
     * 新增spu信息介绍
     */
    @SaCheckPermission("product:spuInfoDesc:add")
    @Log(title = "spu信息介绍", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PmsSpuInfoDescBo bo) {
        return toAjax(pmsSpuInfoDescService.insertByBo(bo));
    }

    /**
     * 修改spu信息介绍
     */
    @SaCheckPermission("product:spuInfoDesc:edit")
    @Log(title = "spu信息介绍", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PmsSpuInfoDescBo bo) {
        return toAjax(pmsSpuInfoDescService.updateByBo(bo));
    }

    /**
     * 删除spu信息介绍
     *
     * @param spuIds 主键串
     */
    @SaCheckPermission("product:spuInfoDesc:remove")
    @Log(title = "spu信息介绍", businessType = BusinessType.DELETE)
    @DeleteMapping("/{spuIds}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("spuIds") Long[] spuIds) {
        return toAjax(pmsSpuInfoDescService.deleteWithValidByIds(List.of(spuIds), true));
    }
}
