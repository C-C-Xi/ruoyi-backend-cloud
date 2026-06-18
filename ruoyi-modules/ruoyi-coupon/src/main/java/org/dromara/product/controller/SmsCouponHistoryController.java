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
import org.dromara.product.domain.vo.SmsCouponHistoryVo;
import org.dromara.product.domain.bo.SmsCouponHistoryBo;
import org.dromara.product.service.ISmsCouponHistoryService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 优惠券领取历史记录
 * 前端访问路由地址为:/product/couponHistory
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/couponHistory")
public class SmsCouponHistoryController extends BaseController {

    private final ISmsCouponHistoryService smsCouponHistoryService;

    /**
     * 查询优惠券领取历史记录列表
     */
    @SaCheckPermission("product:couponHistory:list")
    @GetMapping("/list")
    public TableDataInfo<SmsCouponHistoryVo> list(SmsCouponHistoryBo bo, PageQuery pageQuery) {
        return smsCouponHistoryService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出优惠券领取历史记录列表
     */
    @SaCheckPermission("product:couponHistory:export")
    @Log(title = "优惠券领取历史记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(SmsCouponHistoryBo bo, HttpServletResponse response) {
        List<SmsCouponHistoryVo> list = smsCouponHistoryService.queryList(bo);
        ExcelUtil.exportExcel(list, "优惠券领取历史记录", SmsCouponHistoryVo.class, response);
    }

    /**
     * 获取优惠券领取历史记录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("product:couponHistory:query")
    @GetMapping("/{id}")
    public R<SmsCouponHistoryVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(smsCouponHistoryService.queryById(id));
    }

    /**
     * 新增优惠券领取历史记录
     */
    @SaCheckPermission("product:couponHistory:add")
    @Log(title = "优惠券领取历史记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody SmsCouponHistoryBo bo) {
        return toAjax(smsCouponHistoryService.insertByBo(bo));
    }

    /**
     * 修改优惠券领取历史记录
     */
    @SaCheckPermission("product:couponHistory:edit")
    @Log(title = "优惠券领取历史记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SmsCouponHistoryBo bo) {
        return toAjax(smsCouponHistoryService.updateByBo(bo));
    }

    /**
     * 删除优惠券领取历史记录
     *
     * @param ids 主键串
     */
    @SaCheckPermission("product:couponHistory:remove")
    @Log(title = "优惠券领取历史记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(smsCouponHistoryService.deleteWithValidByIds(List.of(ids), true));
    }
}
