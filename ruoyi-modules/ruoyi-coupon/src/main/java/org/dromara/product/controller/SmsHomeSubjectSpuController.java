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
import org.dromara.product.domain.vo.SmsHomeSubjectSpuVo;
import org.dromara.product.domain.bo.SmsHomeSubjectSpuBo;
import org.dromara.product.service.ISmsHomeSubjectSpuService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 专题商品
 * 前端访问路由地址为:/product/homeSubjectSpu
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/homeSubjectSpu")
public class SmsHomeSubjectSpuController extends BaseController {

    private final ISmsHomeSubjectSpuService smsHomeSubjectSpuService;

    /**
     * 查询专题商品列表
     */
    @SaCheckPermission("product:homeSubjectSpu:list")
    @GetMapping("/list")
    public TableDataInfo<SmsHomeSubjectSpuVo> list(SmsHomeSubjectSpuBo bo, PageQuery pageQuery) {
        return smsHomeSubjectSpuService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出专题商品列表
     */
    @SaCheckPermission("product:homeSubjectSpu:export")
    @Log(title = "专题商品", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(SmsHomeSubjectSpuBo bo, HttpServletResponse response) {
        List<SmsHomeSubjectSpuVo> list = smsHomeSubjectSpuService.queryList(bo);
        ExcelUtil.exportExcel(list, "专题商品", SmsHomeSubjectSpuVo.class, response);
    }

    /**
     * 获取专题商品详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("product:homeSubjectSpu:query")
    @GetMapping("/{id}")
    public R<SmsHomeSubjectSpuVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(smsHomeSubjectSpuService.queryById(id));
    }

    /**
     * 新增专题商品
     */
    @SaCheckPermission("product:homeSubjectSpu:add")
    @Log(title = "专题商品", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody SmsHomeSubjectSpuBo bo) {
        return toAjax(smsHomeSubjectSpuService.insertByBo(bo));
    }

    /**
     * 修改专题商品
     */
    @SaCheckPermission("product:homeSubjectSpu:edit")
    @Log(title = "专题商品", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SmsHomeSubjectSpuBo bo) {
        return toAjax(smsHomeSubjectSpuService.updateByBo(bo));
    }

    /**
     * 删除专题商品
     *
     * @param ids 主键串
     */
    @SaCheckPermission("product:homeSubjectSpu:remove")
    @Log(title = "专题商品", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(smsHomeSubjectSpuService.deleteWithValidByIds(List.of(ids), true));
    }
}
