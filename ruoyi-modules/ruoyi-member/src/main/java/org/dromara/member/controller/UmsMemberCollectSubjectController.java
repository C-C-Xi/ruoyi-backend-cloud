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
import org.dromara.member.domain.vo.UmsMemberCollectSubjectVo;
import org.dromara.member.domain.bo.UmsMemberCollectSubjectBo;
import org.dromara.member.service.IUmsMemberCollectSubjectService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 会员收藏的专题活动
 * 前端访问路由地址为:/member/memberCollectSubject
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/memberCollectSubject")
public class UmsMemberCollectSubjectController extends BaseController {

    private final IUmsMemberCollectSubjectService umsMemberCollectSubjectService;

    /**
     * 查询会员收藏的专题活动列表
     */
    @SaCheckPermission("member:memberCollectSubject:list")
    @GetMapping("/list")
    public TableDataInfo<UmsMemberCollectSubjectVo> list(UmsMemberCollectSubjectBo bo, PageQuery pageQuery) {
        return umsMemberCollectSubjectService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出会员收藏的专题活动列表
     */
    @SaCheckPermission("member:memberCollectSubject:export")
    @Log(title = "会员收藏的专题活动", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(UmsMemberCollectSubjectBo bo, HttpServletResponse response) {
        List<UmsMemberCollectSubjectVo> list = umsMemberCollectSubjectService.queryList(bo);
        ExcelUtil.exportExcel(list, "会员收藏的专题活动", UmsMemberCollectSubjectVo.class, response);
    }

    /**
     * 获取会员收藏的专题活动详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("member:memberCollectSubject:query")
    @GetMapping("/{id}")
    public R<UmsMemberCollectSubjectVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(umsMemberCollectSubjectService.queryById(id));
    }

    /**
     * 新增会员收藏的专题活动
     */
    @SaCheckPermission("member:memberCollectSubject:add")
    @Log(title = "会员收藏的专题活动", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody UmsMemberCollectSubjectBo bo) {
        return toAjax(umsMemberCollectSubjectService.insertByBo(bo));
    }

    /**
     * 修改会员收藏的专题活动
     */
    @SaCheckPermission("member:memberCollectSubject:edit")
    @Log(title = "会员收藏的专题活动", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody UmsMemberCollectSubjectBo bo) {
        return toAjax(umsMemberCollectSubjectService.updateByBo(bo));
    }

    /**
     * 删除会员收藏的专题活动
     *
     * @param ids 主键串
     */
    @SaCheckPermission("member:memberCollectSubject:remove")
    @Log(title = "会员收藏的专题活动", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(umsMemberCollectSubjectService.deleteWithValidByIds(List.of(ids), true));
    }
}
