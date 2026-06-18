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
import org.dromara.member.domain.vo.UmsIntegrationChangeHistoryVo;
import org.dromara.member.domain.bo.UmsIntegrationChangeHistoryBo;
import org.dromara.member.service.IUmsIntegrationChangeHistoryService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 积分变化历史记录
 * 前端访问路由地址为:/member/integrationChangeHistory
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/integrationChangeHistory")
public class UmsIntegrationChangeHistoryController extends BaseController {

    private final IUmsIntegrationChangeHistoryService umsIntegrationChangeHistoryService;

    /**
     * 查询积分变化历史记录列表
     */
    @SaCheckPermission("member:integrationChangeHistory:list")
    @GetMapping("/list")
    public TableDataInfo<UmsIntegrationChangeHistoryVo> list(UmsIntegrationChangeHistoryBo bo, PageQuery pageQuery) {
        return umsIntegrationChangeHistoryService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出积分变化历史记录列表
     */
    @SaCheckPermission("member:integrationChangeHistory:export")
    @Log(title = "积分变化历史记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(UmsIntegrationChangeHistoryBo bo, HttpServletResponse response) {
        List<UmsIntegrationChangeHistoryVo> list = umsIntegrationChangeHistoryService.queryList(bo);
        ExcelUtil.exportExcel(list, "积分变化历史记录", UmsIntegrationChangeHistoryVo.class, response);
    }

    /**
     * 获取积分变化历史记录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("member:integrationChangeHistory:query")
    @GetMapping("/{id}")
    public R<UmsIntegrationChangeHistoryVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(umsIntegrationChangeHistoryService.queryById(id));
    }

    /**
     * 新增积分变化历史记录
     */
    @SaCheckPermission("member:integrationChangeHistory:add")
    @Log(title = "积分变化历史记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody UmsIntegrationChangeHistoryBo bo) {
        return toAjax(umsIntegrationChangeHistoryService.insertByBo(bo));
    }

    /**
     * 修改积分变化历史记录
     */
    @SaCheckPermission("member:integrationChangeHistory:edit")
    @Log(title = "积分变化历史记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody UmsIntegrationChangeHistoryBo bo) {
        return toAjax(umsIntegrationChangeHistoryService.updateByBo(bo));
    }

    /**
     * 删除积分变化历史记录
     *
     * @param ids 主键串
     */
    @SaCheckPermission("member:integrationChangeHistory:remove")
    @Log(title = "积分变化历史记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(umsIntegrationChangeHistoryService.deleteWithValidByIds(List.of(ids), true));
    }
}
