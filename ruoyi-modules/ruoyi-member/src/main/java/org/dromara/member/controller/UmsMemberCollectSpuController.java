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
import org.dromara.member.domain.vo.UmsMemberCollectSpuVo;
import org.dromara.member.domain.bo.UmsMemberCollectSpuBo;
import org.dromara.member.service.IUmsMemberCollectSpuService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 会员收藏的商品
 * 前端访问路由地址为:/member/memberCollectSpu
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/memberCollectSpu")
public class UmsMemberCollectSpuController extends BaseController {

    private final IUmsMemberCollectSpuService umsMemberCollectSpuService;

    /**
     * 查询会员收藏的商品列表
     */
    @SaCheckPermission("member:memberCollectSpu:list")
    @GetMapping("/list")
    public TableDataInfo<UmsMemberCollectSpuVo> list(UmsMemberCollectSpuBo bo, PageQuery pageQuery) {
        return umsMemberCollectSpuService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出会员收藏的商品列表
     */
    @SaCheckPermission("member:memberCollectSpu:export")
    @Log(title = "会员收藏的商品", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(UmsMemberCollectSpuBo bo, HttpServletResponse response) {
        List<UmsMemberCollectSpuVo> list = umsMemberCollectSpuService.queryList(bo);
        ExcelUtil.exportExcel(list, "会员收藏的商品", UmsMemberCollectSpuVo.class, response);
    }

    /**
     * 获取会员收藏的商品详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("member:memberCollectSpu:query")
    @GetMapping("/{id}")
    public R<UmsMemberCollectSpuVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(umsMemberCollectSpuService.queryById(id));
    }

    /**
     * 新增会员收藏的商品
     */
    @SaCheckPermission("member:memberCollectSpu:add")
    @Log(title = "会员收藏的商品", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody UmsMemberCollectSpuBo bo) {
        return toAjax(umsMemberCollectSpuService.insertByBo(bo));
    }

    /**
     * 修改会员收藏的商品
     */
    @SaCheckPermission("member:memberCollectSpu:edit")
    @Log(title = "会员收藏的商品", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody UmsMemberCollectSpuBo bo) {
        return toAjax(umsMemberCollectSpuService.updateByBo(bo));
    }

    /**
     * 删除会员收藏的商品
     *
     * @param ids 主键串
     */
    @SaCheckPermission("member:memberCollectSpu:remove")
    @Log(title = "会员收藏的商品", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(umsMemberCollectSpuService.deleteWithValidByIds(List.of(ids), true));
    }
}
