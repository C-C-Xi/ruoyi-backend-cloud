package org.dromara.order.controller;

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
import org.dromara.order.domain.vo.OmsOrderReturnApplyVo;
import org.dromara.order.domain.bo.OmsOrderReturnApplyBo;
import org.dromara.order.service.IOmsOrderReturnApplyService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 订单退货申请
 * 前端访问路由地址为:/order/orderReturnApply
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/orderReturnApply")
public class OmsOrderReturnApplyController extends BaseController {

    private final IOmsOrderReturnApplyService omsOrderReturnApplyService;

    /**
     * 查询订单退货申请列表
     */
    @SaCheckPermission("order:orderReturnApply:list")
    @GetMapping("/list")
    public TableDataInfo<OmsOrderReturnApplyVo> list(OmsOrderReturnApplyBo bo, PageQuery pageQuery) {
        return omsOrderReturnApplyService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出订单退货申请列表
     */
    @SaCheckPermission("order:orderReturnApply:export")
    @Log(title = "订单退货申请", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(OmsOrderReturnApplyBo bo, HttpServletResponse response) {
        List<OmsOrderReturnApplyVo> list = omsOrderReturnApplyService.queryList(bo);
        ExcelUtil.exportExcel(list, "订单退货申请", OmsOrderReturnApplyVo.class, response);
    }

    /**
     * 获取订单退货申请详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("order:orderReturnApply:query")
    @GetMapping("/{id}")
    public R<OmsOrderReturnApplyVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(omsOrderReturnApplyService.queryById(id));
    }

    /**
     * 新增订单退货申请
     */
    @SaCheckPermission("order:orderReturnApply:add")
    @Log(title = "订单退货申请", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody OmsOrderReturnApplyBo bo) {
        return toAjax(omsOrderReturnApplyService.insertByBo(bo));
    }

    /**
     * 修改订单退货申请
     */
    @SaCheckPermission("order:orderReturnApply:edit")
    @Log(title = "订单退货申请", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody OmsOrderReturnApplyBo bo) {
        return toAjax(omsOrderReturnApplyService.updateByBo(bo));
    }

    /**
     * 删除订单退货申请
     *
     * @param ids 主键串
     */
    @SaCheckPermission("order:orderReturnApply:remove")
    @Log(title = "订单退货申请", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(omsOrderReturnApplyService.deleteWithValidByIds(List.of(ids), true));
    }
}
