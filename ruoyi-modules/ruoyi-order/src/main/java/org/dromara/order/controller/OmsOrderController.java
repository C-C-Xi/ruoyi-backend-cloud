package org.dromara.order.controller;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.*;
import cn.dev33.satoken.annotation.SaCheckPermission;
import org.dromara.common.openfeign.client.ProductClient;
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
import org.dromara.order.domain.vo.OmsOrderVo;
import org.dromara.order.domain.bo.OmsOrderBo;
import org.dromara.order.service.IOmsOrderService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 订单
 * 前端访问路由地址为:/order/order
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/order")
public class OmsOrderController extends BaseController {

    private final IOmsOrderService omsOrderService;

    private final ProductClient productClient;

    /**
     * 查询品牌列表
     */
    @GetMapping("/brand/all")
    public String getAllBrands(HttpServletRequest request) {
        System.out.println(productClient.getAllBrands());
        return productClient.getAllBrands();
    }
    /**
     * 查询订单列表
     */
    @SaCheckPermission("order:order:list")
    @GetMapping("/list")
    public TableDataInfo<OmsOrderVo> list(OmsOrderBo bo, PageQuery pageQuery) {
        return omsOrderService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出订单列表
     */
    @SaCheckPermission("order:order:export")
    @Log(title = "订单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(OmsOrderBo bo, HttpServletResponse response) {
        List<OmsOrderVo> list = omsOrderService.queryList(bo);
        ExcelUtil.exportExcel(list, "订单", OmsOrderVo.class, response);
    }
//    /**
//     * 大量导出订单列表
//     */
//    @SaCheckPermission("order:order:export")
//    @Log(title = "订单", businessType = BusinessType.EXPORT)
//    @PostMapping("/export/batch")
//    public void exportBatch(OmsOrderBo bo, HttpServletResponse response) {
//        omsOrderService.exportBatch(bo, response);
//
//    }

    /**
     * 获取订单详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("order:order:query")
    @GetMapping("/{id}")
    public R<OmsOrderVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(omsOrderService.queryById(id));
    }

    /**
     * 新增订单
     */
    @SaCheckPermission("order:order:add")
    @Log(title = "订单", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody OmsOrderBo bo) {
        return toAjax(omsOrderService.insertByBo(bo));
    }

    /**
     * 修改订单
     */
    @SaCheckPermission("order:order:edit")
    @Log(title = "订单", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody OmsOrderBo bo) {
        return toAjax(omsOrderService.updateByBo(bo));
    }

    /**
     * 删除订单
     *
     * @param ids 主键串
     */
    @SaCheckPermission("order:order:remove")
    @Log(title = "订单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(omsOrderService.deleteWithValidByIds(List.of(ids), true));
    }
}
