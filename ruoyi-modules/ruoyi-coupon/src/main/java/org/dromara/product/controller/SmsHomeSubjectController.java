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
import org.dromara.product.domain.vo.SmsHomeSubjectVo;
import org.dromara.product.domain.bo.SmsHomeSubjectBo;
import org.dromara.product.service.ISmsHomeSubjectService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】
 * 前端访问路由地址为:/product/homeSubject
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/homeSubject")
public class SmsHomeSubjectController extends BaseController {

    private final ISmsHomeSubjectService smsHomeSubjectService;

    /**
     * 查询首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】列表
     */
    @SaCheckPermission("product:homeSubject:list")
    @GetMapping("/list")
    public TableDataInfo<SmsHomeSubjectVo> list(SmsHomeSubjectBo bo, PageQuery pageQuery) {
        return smsHomeSubjectService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】列表
     */
    @SaCheckPermission("product:homeSubject:export")
    @Log(title = "首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(SmsHomeSubjectBo bo, HttpServletResponse response) {
        List<SmsHomeSubjectVo> list = smsHomeSubjectService.queryList(bo);
        ExcelUtil.exportExcel(list, "首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】", SmsHomeSubjectVo.class, response);
    }

    /**
     * 获取首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("product:homeSubject:query")
    @GetMapping("/{id}")
    public R<SmsHomeSubjectVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(smsHomeSubjectService.queryById(id));
    }

    /**
     * 新增首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】
     */
    @SaCheckPermission("product:homeSubject:add")
    @Log(title = "首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody SmsHomeSubjectBo bo) {
        return toAjax(smsHomeSubjectService.insertByBo(bo));
    }

    /**
     * 修改首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】
     */
    @SaCheckPermission("product:homeSubject:edit")
    @Log(title = "首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SmsHomeSubjectBo bo) {
        return toAjax(smsHomeSubjectService.updateByBo(bo));
    }

    /**
     * 删除首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】
     *
     * @param ids 主键串
     */
    @SaCheckPermission("product:homeSubject:remove")
    @Log(title = "首页专题【jd首页下面很多专题，每个专题链接新的页面，展示专题商品信息】", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(smsHomeSubjectService.deleteWithValidByIds(List.of(ids), true));
    }
}
