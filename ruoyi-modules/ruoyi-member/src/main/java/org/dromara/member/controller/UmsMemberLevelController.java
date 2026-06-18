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
import org.dromara.member.domain.vo.UmsMemberLevelVo;
import org.dromara.member.domain.bo.UmsMemberLevelBo;
import org.dromara.member.service.IUmsMemberLevelService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 会员等级
 * 前端访问路由地址为:/member/memberLevel
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/memberLevel")
public class UmsMemberLevelController extends BaseController {

    private final IUmsMemberLevelService umsMemberLevelService;

    /**
     * 查询会员等级列表
     */
    @SaCheckPermission("member:memberLevel:list")
    @GetMapping("/list")
    public TableDataInfo<UmsMemberLevelVo> list(UmsMemberLevelBo bo, PageQuery pageQuery) {
        return umsMemberLevelService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出会员等级列表
     */
    @SaCheckPermission("member:memberLevel:export")
    @Log(title = "会员等级", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(UmsMemberLevelBo bo, HttpServletResponse response) {
        List<UmsMemberLevelVo> list = umsMemberLevelService.queryList(bo);
        ExcelUtil.exportExcel(list, "会员等级", UmsMemberLevelVo.class, response);
    }

    /**
     * 获取会员等级详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("member:memberLevel:query")
    @GetMapping("/{id}")
    public R<UmsMemberLevelVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(umsMemberLevelService.queryById(id));
    }

    /**
     * 新增会员等级
     */
    @SaCheckPermission("member:memberLevel:add")
    @Log(title = "会员等级", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody UmsMemberLevelBo bo) {
        return toAjax(umsMemberLevelService.insertByBo(bo));
    }

    /**
     * 修改会员等级
     */
    @SaCheckPermission("member:memberLevel:edit")
    @Log(title = "会员等级", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody UmsMemberLevelBo bo) {
        return toAjax(umsMemberLevelService.updateByBo(bo));
    }

    /**
     * 删除会员等级
     *
     * @param ids 主键串
     */
    @SaCheckPermission("member:memberLevel:remove")
    @Log(title = "会员等级", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(umsMemberLevelService.deleteWithValidByIds(List.of(ids), true));
    }
}
