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
import org.dromara.order.domain.vo.OmsOrderItemVo;
import org.dromara.order.domain.bo.OmsOrderItemBo;
import org.dromara.order.service.IOmsOrderItemService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 订单项信息
 * 前端访问路由地址为:/order/orderItem
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/orderItem")
public class OmsOrderItemController extends BaseController {

    private final IOmsOrderItemService omsOrderItemService;

    /**
     * 查询订单项信息列表
     */
    @SaCheckPermission("order:orderItem:list")
    @GetMapping("/list")
    public TableDataInfo<OmsOrderItemVo> list(OmsOrderItemBo bo, PageQuery pageQuery) {
        return omsOrderItemService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出订单项信息列表
     */
    @SaCheckPermission("order:orderItem:export")
    @Log(title = "订单项信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(OmsOrderItemBo bo, HttpServletResponse response) {
        List<OmsOrderItemVo> list = omsOrderItemService.queryList(bo);
        ExcelUtil.exportExcel(list, "订单项信息", OmsOrderItemVo.class, response);
    }

    /**
     * 获取订单项信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("order:orderItem:query")
    @GetMapping("/{id}")
    public R<OmsOrderItemVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(omsOrderItemService.queryById(id));
    }

    /**
     * 新增订单项信息
     */
    @SaCheckPermission("order:orderItem:add")
    @Log(title = "订单项信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody OmsOrderItemBo bo) {
        return toAjax(omsOrderItemService.insertByBo(bo));
    }

    /**
     * 修改订单项信息
     */
    @SaCheckPermission("order:orderItem:edit")
    @Log(title = "订单项信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody OmsOrderItemBo bo) {
        return toAjax(omsOrderItemService.updateByBo(bo));
    }

    /**
     * 删除订单项信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("order:orderItem:remove")
    @Log(title = "订单项信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(omsOrderItemService.deleteWithValidByIds(List.of(ids), true));
    }
}
