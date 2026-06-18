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
import org.dromara.product.domain.vo.PmsSpuImagesVo;
import org.dromara.product.domain.bo.PmsSpuImagesBo;
import org.dromara.product.service.IPmsSpuImagesService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * spu图片
 * 前端访问路由地址为:/product/spuImages
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/spuImages")
public class PmsSpuImagesController extends BaseController {

    private final IPmsSpuImagesService pmsSpuImagesService;

    /**
     * 查询spu图片列表
     */
    @SaCheckPermission("product:spuImages:list")
    @GetMapping("/list")
    public TableDataInfo<PmsSpuImagesVo> list(PmsSpuImagesBo bo, PageQuery pageQuery) {
        return pmsSpuImagesService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出spu图片列表
     */
    @SaCheckPermission("product:spuImages:export")
    @Log(title = "spu图片", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PmsSpuImagesBo bo, HttpServletResponse response) {
        List<PmsSpuImagesVo> list = pmsSpuImagesService.queryList(bo);
        ExcelUtil.exportExcel(list, "spu图片", PmsSpuImagesVo.class, response);
    }

    /**
     * 获取spu图片详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("product:spuImages:query")
    @GetMapping("/{id}")
    public R<PmsSpuImagesVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(pmsSpuImagesService.queryById(id));
    }

    /**
     * 新增spu图片
     */
    @SaCheckPermission("product:spuImages:add")
    @Log(title = "spu图片", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PmsSpuImagesBo bo) {
        return toAjax(pmsSpuImagesService.insertByBo(bo));
    }

    /**
     * 修改spu图片
     */
    @SaCheckPermission("product:spuImages:edit")
    @Log(title = "spu图片", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PmsSpuImagesBo bo) {
        return toAjax(pmsSpuImagesService.updateByBo(bo));
    }

    /**
     * 删除spu图片
     *
     * @param ids 主键串
     */
    @SaCheckPermission("product:spuImages:remove")
    @Log(title = "spu图片", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(pmsSpuImagesService.deleteWithValidByIds(List.of(ids), true));
    }
}
