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
import org.dromara.order.domain.vo.OmsOrderOperateHistoryVo;
import org.dromara.order.domain.bo.OmsOrderOperateHistoryBo;
import org.dromara.order.service.IOmsOrderOperateHistoryService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 订单操作历史记录
 * 前端访问路由地址为:/order/orderOperateHistory
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/orderOperateHistory")
public class OmsOrderOperateHistoryController extends BaseController {

    private final IOmsOrderOperateHistoryService omsOrderOperateHistoryService;

    /**
     * 查询订单操作历史记录列表
     */
    @SaCheckPermission("order:orderOperateHistory:list")
    @GetMapping("/list")
    public TableDataInfo<OmsOrderOperateHistoryVo> list(OmsOrderOperateHistoryBo bo, PageQuery pageQuery) {
        return omsOrderOperateHistoryService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出订单操作历史记录列表
     */
    @SaCheckPermission("order:orderOperateHistory:export")
    @Log(title = "订单操作历史记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(OmsOrderOperateHistoryBo bo, HttpServletResponse response) {
        List<OmsOrderOperateHistoryVo> list = omsOrderOperateHistoryService.queryList(bo);
        ExcelUtil.exportExcel(list, "订单操作历史记录", OmsOrderOperateHistoryVo.class, response);
    }

    /**
     * 获取订单操作历史记录详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("order:orderOperateHistory:query")
    @GetMapping("/{id}")
    public R<OmsOrderOperateHistoryVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(omsOrderOperateHistoryService.queryById(id));
    }

    /**
     * 新增订单操作历史记录
     */
    @SaCheckPermission("order:orderOperateHistory:add")
    @Log(title = "订单操作历史记录", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody OmsOrderOperateHistoryBo bo) {
        return toAjax(omsOrderOperateHistoryService.insertByBo(bo));
    }

    /**
     * 修改订单操作历史记录
     */
    @SaCheckPermission("order:orderOperateHistory:edit")
    @Log(title = "订单操作历史记录", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody OmsOrderOperateHistoryBo bo) {
        return toAjax(omsOrderOperateHistoryService.updateByBo(bo));
    }

    /**
     * 删除订单操作历史记录
     *
     * @param ids 主键串
     */
    @SaCheckPermission("order:orderOperateHistory:remove")
    @Log(title = "订单操作历史记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(omsOrderOperateHistoryService.deleteWithValidByIds(List.of(ids), true));
    }
}
