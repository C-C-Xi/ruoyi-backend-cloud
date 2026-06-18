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
import org.dromara.order.domain.vo.OmsPaymentInfoVo;
import org.dromara.order.domain.bo.OmsPaymentInfoBo;
import org.dromara.order.service.IOmsPaymentInfoService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 支付信息
 * 前端访问路由地址为:/order/paymentInfo
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/paymentInfo")
public class OmsPaymentInfoController extends BaseController {

    private final IOmsPaymentInfoService omsPaymentInfoService;

    /**
     * 查询支付信息列表
     */
    @SaCheckPermission("order:paymentInfo:list")
    @GetMapping("/list")
    public TableDataInfo<OmsPaymentInfoVo> list(OmsPaymentInfoBo bo, PageQuery pageQuery) {
        return omsPaymentInfoService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出支付信息列表
     */
    @SaCheckPermission("order:paymentInfo:export")
    @Log(title = "支付信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(OmsPaymentInfoBo bo, HttpServletResponse response) {
        List<OmsPaymentInfoVo> list = omsPaymentInfoService.queryList(bo);
        ExcelUtil.exportExcel(list, "支付信息", OmsPaymentInfoVo.class, response);
    }

    /**
     * 获取支付信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("order:paymentInfo:query")
    @GetMapping("/{id}")
    public R<OmsPaymentInfoVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(omsPaymentInfoService.queryById(id));
    }

    /**
     * 新增支付信息
     */
    @SaCheckPermission("order:paymentInfo:add")
    @Log(title = "支付信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody OmsPaymentInfoBo bo) {
        return toAjax(omsPaymentInfoService.insertByBo(bo));
    }

    /**
     * 修改支付信息
     */
    @SaCheckPermission("order:paymentInfo:edit")
    @Log(title = "支付信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody OmsPaymentInfoBo bo) {
        return toAjax(omsPaymentInfoService.updateByBo(bo));
    }

    /**
     * 删除支付信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("order:paymentInfo:remove")
    @Log(title = "支付信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(omsPaymentInfoService.deleteWithValidByIds(List.of(ids), true));
    }
}
