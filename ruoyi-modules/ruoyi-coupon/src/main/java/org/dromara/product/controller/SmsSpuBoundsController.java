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
import org.dromara.product.domain.vo.SmsSpuBoundsVo;
import org.dromara.product.domain.bo.SmsSpuBoundsBo;
import org.dromara.product.service.ISmsSpuBoundsService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 商品spu积分设置
 * 前端访问路由地址为:/product/spuBounds
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/spuBounds")
public class SmsSpuBoundsController extends BaseController {

    private final ISmsSpuBoundsService smsSpuBoundsService;

    /**
     * 查询商品spu积分设置列表
     */
    @SaCheckPermission("product:spuBounds:list")
    @GetMapping("/list")
    public TableDataInfo<SmsSpuBoundsVo> list(SmsSpuBoundsBo bo, PageQuery pageQuery) {
        return smsSpuBoundsService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出商品spu积分设置列表
     */
    @SaCheckPermission("product:spuBounds:export")
    @Log(title = "商品spu积分设置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(SmsSpuBoundsBo bo, HttpServletResponse response) {
        List<SmsSpuBoundsVo> list = smsSpuBoundsService.queryList(bo);
        ExcelUtil.exportExcel(list, "商品spu积分设置", SmsSpuBoundsVo.class, response);
    }

    /**
     * 获取商品spu积分设置详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("product:spuBounds:query")
    @GetMapping("/{id}")
    public R<SmsSpuBoundsVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(smsSpuBoundsService.queryById(id));
    }

    /**
     * 新增商品spu积分设置
     */
    @SaCheckPermission("product:spuBounds:add")
    @Log(title = "商品spu积分设置", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody SmsSpuBoundsBo bo) {
        return toAjax(smsSpuBoundsService.insertByBo(bo));
    }

    /**
     * 修改商品spu积分设置
     */
    @SaCheckPermission("product:spuBounds:edit")
    @Log(title = "商品spu积分设置", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SmsSpuBoundsBo bo) {
        return toAjax(smsSpuBoundsService.updateByBo(bo));
    }

    /**
     * 删除商品spu积分设置
     *
     * @param ids 主键串
     */
    @SaCheckPermission("product:spuBounds:remove")
    @Log(title = "商品spu积分设置", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(smsSpuBoundsService.deleteWithValidByIds(List.of(ids), true));
    }
}
