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
import org.dromara.product.domain.vo.PmsCommentReplayVo;
import org.dromara.product.domain.bo.PmsCommentReplayBo;
import org.dromara.product.service.IPmsCommentReplayService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 商品评价回复关系
 * 前端访问路由地址为:/product/commentReplay
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/commentReplay")
public class PmsCommentReplayController extends BaseController {

    private final IPmsCommentReplayService pmsCommentReplayService;

    /**
     * 查询商品评价回复关系列表
     */
    @SaCheckPermission("product:commentReplay:list")
    @GetMapping("/list")
    public TableDataInfo<PmsCommentReplayVo> list(PmsCommentReplayBo bo, PageQuery pageQuery) {
        return pmsCommentReplayService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出商品评价回复关系列表
     */
    @SaCheckPermission("product:commentReplay:export")
    @Log(title = "商品评价回复关系", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PmsCommentReplayBo bo, HttpServletResponse response) {
        List<PmsCommentReplayVo> list = pmsCommentReplayService.queryList(bo);
        ExcelUtil.exportExcel(list, "商品评价回复关系", PmsCommentReplayVo.class, response);
    }

    /**
     * 获取商品评价回复关系详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("product:commentReplay:query")
    @GetMapping("/{id}")
    public R<PmsCommentReplayVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(pmsCommentReplayService.queryById(id));
    }

    /**
     * 新增商品评价回复关系
     */
    @SaCheckPermission("product:commentReplay:add")
    @Log(title = "商品评价回复关系", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PmsCommentReplayBo bo) {
        return toAjax(pmsCommentReplayService.insertByBo(bo));
    }

    /**
     * 修改商品评价回复关系
     */
    @SaCheckPermission("product:commentReplay:edit")
    @Log(title = "商品评价回复关系", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PmsCommentReplayBo bo) {
        return toAjax(pmsCommentReplayService.updateByBo(bo));
    }

    /**
     * 删除商品评价回复关系
     *
     * @param ids 主键串
     */
    @SaCheckPermission("product:commentReplay:remove")
    @Log(title = "商品评价回复关系", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(pmsCommentReplayService.deleteWithValidByIds(List.of(ids), true));
    }
}
