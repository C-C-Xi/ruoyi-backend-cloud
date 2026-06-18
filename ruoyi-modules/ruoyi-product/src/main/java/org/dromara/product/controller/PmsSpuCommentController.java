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
import org.dromara.product.domain.vo.PmsSpuCommentVo;
import org.dromara.product.domain.bo.PmsSpuCommentBo;
import org.dromara.product.service.IPmsSpuCommentService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 商品评价
 * 前端访问路由地址为:/product/spuComment
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/spuComment")
public class PmsSpuCommentController extends BaseController {

    private final IPmsSpuCommentService pmsSpuCommentService;

    /**
     * 查询商品评价列表
     */
    @SaCheckPermission("product:spuComment:list")
    @GetMapping("/list")
    public TableDataInfo<PmsSpuCommentVo> list(PmsSpuCommentBo bo, PageQuery pageQuery) {
        return pmsSpuCommentService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出商品评价列表
     */
    @SaCheckPermission("product:spuComment:export")
    @Log(title = "商品评价", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(PmsSpuCommentBo bo, HttpServletResponse response) {
        List<PmsSpuCommentVo> list = pmsSpuCommentService.queryList(bo);
        ExcelUtil.exportExcel(list, "商品评价", PmsSpuCommentVo.class, response);
    }

    /**
     * 获取商品评价详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("product:spuComment:query")
    @GetMapping("/{id}")
    public R<PmsSpuCommentVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(pmsSpuCommentService.queryById(id));
    }

    /**
     * 新增商品评价
     */
    @SaCheckPermission("product:spuComment:add")
    @Log(title = "商品评价", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody PmsSpuCommentBo bo) {
        return toAjax(pmsSpuCommentService.insertByBo(bo));
    }

    /**
     * 修改商品评价
     */
    @SaCheckPermission("product:spuComment:edit")
    @Log(title = "商品评价", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody PmsSpuCommentBo bo) {
        return toAjax(pmsSpuCommentService.updateByBo(bo));
    }

    /**
     * 删除商品评价
     *
     * @param ids 主键串
     */
    @SaCheckPermission("product:spuComment:remove")
    @Log(title = "商品评价", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(pmsSpuCommentService.deleteWithValidByIds(List.of(ids), true));
    }
}
