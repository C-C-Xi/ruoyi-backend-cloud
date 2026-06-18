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
import org.dromara.member.domain.vo.UmsMemberVo;
import org.dromara.member.domain.bo.UmsMemberBo;
import org.dromara.member.service.IUmsMemberService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 会员
 * 前端访问路由地址为:/member/member
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/member")
public class UmsMemberController extends BaseController {

    private final IUmsMemberService umsMemberService;

    /**
     * 查询会员列表
     */
    @SaCheckPermission("member:member:list")
    @GetMapping("/list")
    public TableDataInfo<UmsMemberVo> list(UmsMemberBo bo, PageQuery pageQuery) {
        return umsMemberService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出会员列表
     */
    @SaCheckPermission("member:member:export")
    @Log(title = "会员", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(UmsMemberBo bo, HttpServletResponse response) {
        List<UmsMemberVo> list = umsMemberService.queryList(bo);
        ExcelUtil.exportExcel(list, "会员", UmsMemberVo.class, response);
    }

    /**
     * 获取会员详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("member:member:query")
    @GetMapping("/{id}")
    public R<UmsMemberVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(umsMemberService.queryById(id));
    }

    /**
     * 新增会员
     */
    @SaCheckPermission("member:member:add")
    @Log(title = "会员", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody UmsMemberBo bo) {
        return toAjax(umsMemberService.insertByBo(bo));
    }

    /**
     * 修改会员
     */
    @SaCheckPermission("member:member:edit")
    @Log(title = "会员", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody UmsMemberBo bo) {
        return toAjax(umsMemberService.updateByBo(bo));
    }

    /**
     * 删除会员
     *
     * @param ids 主键串
     */
    @SaCheckPermission("member:member:remove")
    @Log(title = "会员", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(umsMemberService.deleteWithValidByIds(List.of(ids), true));
    }
}
