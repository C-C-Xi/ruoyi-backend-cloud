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
import org.dromara.order.domain.vo.OmsOrderSettingVo;
import org.dromara.order.domain.bo.OmsOrderSettingBo;
import org.dromara.order.service.IOmsOrderSettingService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 订单配置信息
 * 前端访问路由地址为:/order/orderSetting
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/orderSetting")
public class OmsOrderSettingController extends BaseController {

    private final IOmsOrderSettingService omsOrderSettingService;

    /**
     * 查询订单配置信息列表
     */
    @SaCheckPermission("order:orderSetting:list")
    @GetMapping("/list")
    public TableDataInfo<OmsOrderSettingVo> list(OmsOrderSettingBo bo, PageQuery pageQuery) {
        return omsOrderSettingService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出订单配置信息列表
     */
    @SaCheckPermission("order:orderSetting:export")
    @Log(title = "订单配置信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(OmsOrderSettingBo bo, HttpServletResponse response) {
        List<OmsOrderSettingVo> list = omsOrderSettingService.queryList(bo);
        ExcelUtil.exportExcel(list, "订单配置信息", OmsOrderSettingVo.class, response);
    }

    /**
     * 获取订单配置信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("order:orderSetting:query")
    @GetMapping("/{id}")
    public R<OmsOrderSettingVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(omsOrderSettingService.queryById(id));
    }

    /**
     * 新增订单配置信息
     */
    @SaCheckPermission("order:orderSetting:add")
    @Log(title = "订单配置信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody OmsOrderSettingBo bo) {
        return toAjax(omsOrderSettingService.insertByBo(bo));
    }

    /**
     * 修改订单配置信息
     */
    @SaCheckPermission("order:orderSetting:edit")
    @Log(title = "订单配置信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody OmsOrderSettingBo bo) {
        return toAjax(omsOrderSettingService.updateByBo(bo));
    }

    /**
     * 删除订单配置信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("order:orderSetting:remove")
    @Log(title = "订单配置信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(omsOrderSettingService.deleteWithValidByIds(List.of(ids), true));
    }
}
