package org.dromara.member.controller;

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
import org.dromara.member.domain.vo.UmsMemberLoginLogVo;
import org.dromara.member.domain.bo.UmsMemberLoginLogBo;
import org.dromara.member.service.IUmsMemberLoginLogService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 会员登录记录
 * 前端访问路由地址为:/member/memberLoginLog
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/memberLoginLog")
public class UmsMemberLoginLogController extends BaseController {

    private final IUmsMemberLoginLogService umsMemberLoginLogService;

    /**
     * 查询会员登录记录列表
     */
    @SaCheckPermission("member:memberLoginLog:list")
    @GetMapping("/list")
    public TableDataInfo<UmsMemberLoginLogVo> list(UmsMemberLoginLogBo bo, PageQuery pageQuery) {
        return umsMemberLoginLogService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出会员登录记录列表
     */
    @SaCheckPermission("member:memberLoginLog:export")
    @Log(title = "会员登录记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(UmsMemberLoginLogBo bo, HttpServletResponse response) {
        List<UmsMemberLoginLogVo> list = umsMemberLoginLogService.queryList(bo);
        ExcelUtil.exportExcel(list, "会员登录记录", UmsMemberLoginLogVo.class, response);
    }

    /**
     * 获取会员登录记录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("member:memberLoginLog:query")
    @GetMapping("/{id}")
    public R<UmsMemberLoginLogVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(umsMemberLoginLogService.queryById(id));
    }

    /**
     * 新增会员登录记录
     */
    @SaCheckPermission("member:memberLoginLog:add")
    @Log(title = "会员登录记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody UmsMemberLoginLogBo bo) {
        return toAjax(umsMemberLoginLogService.insertByBo(bo));
    }

    /**
     * 修改会员登录记录
     */
    @SaCheckPermission("member:memberLoginLog:edit")
    @Log(title = "会员登录记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody UmsMemberLoginLogBo bo) {
        return toAjax(umsMemberLoginLogService.updateByBo(bo));
    }

    /**
     * 删除会员登录记录
     *
     * @param ids 主键串
     */
    @SaCheckPermission("member:memberLoginLog:remove")
    @Log(title = "会员登录记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(umsMemberLoginLogService.deleteWithValidByIds(List.of(ids), true));
    }
}
