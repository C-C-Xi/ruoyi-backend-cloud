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
import org.dromara.member.domain.vo.UmsGrowthChangeHistoryVo;
import org.dromara.member.domain.bo.UmsGrowthChangeHistoryBo;
import org.dromara.member.service.IUmsGrowthChangeHistoryService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 成长值变化历史记录
 * 前端访问路由地址为:/member/growthChangeHistory
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/growthChangeHistory")
public class UmsGrowthChangeHistoryController extends BaseController {

    private final IUmsGrowthChangeHistoryService umsGrowthChangeHistoryService;

    /**
     * 查询成长值变化历史记录列表
     */
    @SaCheckPermission("member:growthChangeHistory:list")
    @GetMapping("/list")
    public TableDataInfo<UmsGrowthChangeHistoryVo> list(UmsGrowthChangeHistoryBo bo, PageQuery pageQuery) {
        return umsGrowthChangeHistoryService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出成长值变化历史记录列表
     */
    @SaCheckPermission("member:growthChangeHistory:export")
    @Log(title = "成长值变化历史记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(UmsGrowthChangeHistoryBo bo, HttpServletResponse response) {
        List<UmsGrowthChangeHistoryVo> list = umsGrowthChangeHistoryService.queryList(bo);
        ExcelUtil.exportExcel(list, "成长值变化历史记录", UmsGrowthChangeHistoryVo.class, response);
    }

    /**
     * 获取成长值变化历史记录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("member:growthChangeHistory:query")
    @GetMapping("/{id}")
    public R<UmsGrowthChangeHistoryVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(umsGrowthChangeHistoryService.queryById(id));
    }

    /**
     * 新增成长值变化历史记录
     */
    @SaCheckPermission("member:growthChangeHistory:add")
    @Log(title = "成长值变化历史记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody UmsGrowthChangeHistoryBo bo) {
        return toAjax(umsGrowthChangeHistoryService.insertByBo(bo));
    }

    /**
     * 修改成长值变化历史记录
     */
    @SaCheckPermission("member:growthChangeHistory:edit")
    @Log(title = "成长值变化历史记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody UmsGrowthChangeHistoryBo bo) {
        return toAjax(umsGrowthChangeHistoryService.updateByBo(bo));
    }

    /**
     * 删除成长值变化历史记录
     *
     * @param ids 主键串
     */
    @SaCheckPermission("member:growthChangeHistory:remove")
    @Log(title = "成长值变化历史记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(umsGrowthChangeHistoryService.deleteWithValidByIds(List.of(ids), true));
    }
}
