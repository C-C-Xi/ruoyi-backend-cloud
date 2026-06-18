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
import org.dromara.product.domain.vo.SmsCouponVo;
import org.dromara.product.domain.bo.SmsCouponBo;
import org.dromara.product.service.ISmsCouponService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 优惠券信息
 * 前端访问路由地址为:/product/coupon
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/coupon")
public class SmsCouponController extends BaseController {

    private final ISmsCouponService smsCouponService;

    /**
     * 查询优惠券信息列表
     */
    @SaCheckPermission("product:coupon:list")
    @GetMapping("/list")
    public TableDataInfo<SmsCouponVo> list(SmsCouponBo bo, PageQuery pageQuery) {
        return smsCouponService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出优惠券信息列表
     */
    @SaCheckPermission("product:coupon:export")
    @Log(title = "优惠券信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(SmsCouponBo bo, HttpServletResponse response) {
        List<SmsCouponVo> list = smsCouponService.queryList(bo);
        ExcelUtil.exportExcel(list, "优惠券信息", SmsCouponVo.class, response);
    }

    /**
     * 获取优惠券信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("product:coupon:query")
    @GetMapping("/{id}")
    public R<SmsCouponVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(smsCouponService.queryById(id));
    }

    /**
     * 新增优惠券信息
     */
    @SaCheckPermission("product:coupon:add")
    @Log(title = "优惠券信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody SmsCouponBo bo) {
        return toAjax(smsCouponService.insertByBo(bo));
    }

    /**
     * 修改优惠券信息
     */
    @SaCheckPermission("product:coupon:edit")
    @Log(title = "优惠券信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SmsCouponBo bo) {
        return toAjax(smsCouponService.updateByBo(bo));
    }

    /**
     * 删除优惠券信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("product:coupon:remove")
    @Log(title = "优惠券信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(smsCouponService.deleteWithValidByIds(List.of(ids), true));
    }
}
