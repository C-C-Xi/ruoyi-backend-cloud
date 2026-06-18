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
import org.dromara.product.domain.vo.SmsCouponSpuCategoryRelationVo;
import org.dromara.product.domain.bo.SmsCouponSpuCategoryRelationBo;
import org.dromara.product.service.ISmsCouponSpuCategoryRelationService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 优惠券分类关联
 * 前端访问路由地址为:/product/couponSpuCategoryRelation
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/couponSpuCategoryRelation")
public class SmsCouponSpuCategoryRelationController extends BaseController {

    private final ISmsCouponSpuCategoryRelationService smsCouponSpuCategoryRelationService;

    /**
     * 查询优惠券分类关联列表
     */
    @SaCheckPermission("product:couponSpuCategoryRelation:list")
    @GetMapping("/list")
    public TableDataInfo<SmsCouponSpuCategoryRelationVo> list(SmsCouponSpuCategoryRelationBo bo, PageQuery pageQuery) {
        return smsCouponSpuCategoryRelationService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出优惠券分类关联列表
     */
    @SaCheckPermission("product:couponSpuCategoryRelation:export")
    @Log(title = "优惠券分类关联", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(SmsCouponSpuCategoryRelationBo bo, HttpServletResponse response) {
        List<SmsCouponSpuCategoryRelationVo> list = smsCouponSpuCategoryRelationService.queryList(bo);
        ExcelUtil.exportExcel(list, "优惠券分类关联", SmsCouponSpuCategoryRelationVo.class, response);
    }

    /**
     * 获取优惠券分类关联详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("product:couponSpuCategoryRelation:query")
    @GetMapping("/{id}")
    public R<SmsCouponSpuCategoryRelationVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(smsCouponSpuCategoryRelationService.queryById(id));
    }

    /**
     * 新增优惠券分类关联
     */
    @SaCheckPermission("product:couponSpuCategoryRelation:add")
    @Log(title = "优惠券分类关联", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody SmsCouponSpuCategoryRelationBo bo) {
        return toAjax(smsCouponSpuCategoryRelationService.insertByBo(bo));
    }

    /**
     * 修改优惠券分类关联
     */
    @SaCheckPermission("product:couponSpuCategoryRelation:edit")
    @Log(title = "优惠券分类关联", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SmsCouponSpuCategoryRelationBo bo) {
        return toAjax(smsCouponSpuCategoryRelationService.updateByBo(bo));
    }

    /**
     * 删除优惠券分类关联
     *
     * @param ids 主键串
     */
    @SaCheckPermission("product:couponSpuCategoryRelation:remove")
    @Log(title = "优惠券分类关联", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(smsCouponSpuCategoryRelationService.deleteWithValidByIds(List.of(ids), true));
    }
}
