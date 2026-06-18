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
import org.dromara.member.domain.vo.UmsMemberStatisticsInfoVo;
import org.dromara.member.domain.bo.UmsMemberStatisticsInfoBo;
import org.dromara.member.service.IUmsMemberStatisticsInfoService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 会员统计信息
 * 前端访问路由地址为:/member/memberStatisticsInfo
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/memberStatisticsInfo")
public class UmsMemberStatisticsInfoController extends BaseController {

    private final IUmsMemberStatisticsInfoService umsMemberStatisticsInfoService;

    /**
     * 查询会员统计信息列表
     */
    @SaCheckPermission("member:memberStatisticsInfo:list")
    @GetMapping("/list")
    public TableDataInfo<UmsMemberStatisticsInfoVo> list(UmsMemberStatisticsInfoBo bo, PageQuery pageQuery) {
        return umsMemberStatisticsInfoService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出会员统计信息列表
     */
    @SaCheckPermission("member:memberStatisticsInfo:export")
    @Log(title = "会员统计信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(UmsMemberStatisticsInfoBo bo, HttpServletResponse response) {
        List<UmsMemberStatisticsInfoVo> list = umsMemberStatisticsInfoService.queryList(bo);
        ExcelUtil.exportExcel(list, "会员统计信息", UmsMemberStatisticsInfoVo.class, response);
    }

    /**
     * 获取会员统计信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("member:memberStatisticsInfo:query")
    @GetMapping("/{id}")
    public R<UmsMemberStatisticsInfoVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(umsMemberStatisticsInfoService.queryById(id));
    }

    /**
     * 新增会员统计信息
     */
    @SaCheckPermission("member:memberStatisticsInfo:add")
    @Log(title = "会员统计信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody UmsMemberStatisticsInfoBo bo) {
        return toAjax(umsMemberStatisticsInfoService.insertByBo(bo));
    }

    /**
     * 修改会员统计信息
     */
    @SaCheckPermission("member:memberStatisticsInfo:edit")
    @Log(title = "会员统计信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody UmsMemberStatisticsInfoBo bo) {
        return toAjax(umsMemberStatisticsInfoService.updateByBo(bo));
    }

    /**
     * 删除会员统计信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("member:memberStatisticsInfo:remove")
    @Log(title = "会员统计信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(umsMemberStatisticsInfoService.deleteWithValidByIds(List.of(ids), true));
    }
}
