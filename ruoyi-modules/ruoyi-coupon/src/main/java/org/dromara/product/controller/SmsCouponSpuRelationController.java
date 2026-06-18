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
import org.dromara.product.domain.vo.SmsCouponSpuRelationVo;
import org.dromara.product.domain.bo.SmsCouponSpuRelationBo;
import org.dromara.product.service.ISmsCouponSpuRelationService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 优惠券与产品关联
 * 前端访问路由地址为:/product/couponSpuRelation
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/couponSpuRelation")
public class SmsCouponSpuRelationController extends BaseController {

    private final ISmsCouponSpuRelationService smsCouponSpuRelationService;

    /**
     * 查询优惠券与产品关联列表
     */
    @SaCheckPermission("product:couponSpuRelation:list")
    @GetMapping("/list")
    public TableDataInfo<SmsCouponSpuRelationVo> list(SmsCouponSpuRelationBo bo, PageQuery pageQuery) {
        return smsCouponSpuRelationService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出优惠券与产品关联列表
     */
    @SaCheckPermission("product:couponSpuRelation:export")
    @Log(title = "优惠券与产品关联", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(SmsCouponSpuRelationBo bo, HttpServletResponse response) {
        List<SmsCouponSpuRelationVo> list = smsCouponSpuRelationService.queryList(bo);
        ExcelUtil.exportExcel(list, "优惠券与产品关联", SmsCouponSpuRelationVo.class, response);
    }

    /**
     * 获取优惠券与产品关联详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("product:couponSpuRelation:query")
    @GetMapping("/{id}")
    public R<SmsCouponSpuRelationVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(smsCouponSpuRelationService.queryById(id));
    }

    /**
     * 新增优惠券与产品关联
     */
    @SaCheckPermission("product:couponSpuRelation:add")
    @Log(title = "优惠券与产品关联", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody SmsCouponSpuRelationBo bo) {
        return toAjax(smsCouponSpuRelationService.insertByBo(bo));
    }

    /**
     * 修改优惠券与产品关联
     */
    @SaCheckPermission("product:couponSpuRelation:edit")
    @Log(title = "优惠券与产品关联", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SmsCouponSpuRelationBo bo) {
        return toAjax(smsCouponSpuRelationService.updateByBo(bo));
    }

    /**
     * 删除优惠券与产品关联
     *
     * @param ids 主键串
     */
    @SaCheckPermission("product:couponSpuRelation:remove")
    @Log(title = "优惠券与产品关联", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(smsCouponSpuRelationService.deleteWithValidByIds(List.of(ids), true));
    }
}
