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
import org.dromara.product.domain.vo.SmsHomeAdvVo;
import org.dromara.product.domain.bo.SmsHomeAdvBo;
import org.dromara.product.service.ISmsHomeAdvService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 首页轮播广告
 * 前端访问路由地址为:/product/homeAdv
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/homeAdv")
public class SmsHomeAdvController extends BaseController {

    private final ISmsHomeAdvService smsHomeAdvService;

    /**
     * 查询首页轮播广告列表
     */
    @SaCheckPermission("product:homeAdv:list")
    @GetMapping("/list")
    public TableDataInfo<SmsHomeAdvVo> list(SmsHomeAdvBo bo, PageQuery pageQuery) {
        return smsHomeAdvService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出首页轮播广告列表
     */
    @SaCheckPermission("product:homeAdv:export")
    @Log(title = "首页轮播广告", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(SmsHomeAdvBo bo, HttpServletResponse response) {
        List<SmsHomeAdvVo> list = smsHomeAdvService.queryList(bo);
        ExcelUtil.exportExcel(list, "首页轮播广告", SmsHomeAdvVo.class, response);
    }

    /**
     * 获取首页轮播广告详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("product:homeAdv:query")
    @GetMapping("/{id}")
    public R<SmsHomeAdvVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(smsHomeAdvService.queryById(id));
    }

    /**
     * 新增首页轮播广告
     */
    @SaCheckPermission("product:homeAdv:add")
    @Log(title = "首页轮播广告", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody SmsHomeAdvBo bo) {
        return toAjax(smsHomeAdvService.insertByBo(bo));
    }

    /**
     * 修改首页轮播广告
     */
    @SaCheckPermission("product:homeAdv:edit")
    @Log(title = "首页轮播广告", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SmsHomeAdvBo bo) {
        return toAjax(smsHomeAdvService.updateByBo(bo));
    }

    /**
     * 删除首页轮播广告
     *
     * @param ids 主键串
     */
    @SaCheckPermission("product:homeAdv:remove")
    @Log(title = "首页轮播广告", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(smsHomeAdvService.deleteWithValidByIds(List.of(ids), true));
    }
}
