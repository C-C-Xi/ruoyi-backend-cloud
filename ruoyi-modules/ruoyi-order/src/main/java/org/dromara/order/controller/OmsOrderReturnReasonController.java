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
import org.dromara.order.domain.vo.OmsOrderReturnReasonVo;
import org.dromara.order.domain.bo.OmsOrderReturnReasonBo;
import org.dromara.order.service.IOmsOrderReturnReasonService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 退货原因
 * 前端访问路由地址为:/order/orderReturnReason
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/orderReturnReason")
public class OmsOrderReturnReasonController extends BaseController {

    private final IOmsOrderReturnReasonService omsOrderReturnReasonService;

    /**
     * 查询退货原因列表
     */
    @SaCheckPermission("order:orderReturnReason:list")
    @GetMapping("/list")
    public TableDataInfo<OmsOrderReturnReasonVo> list(OmsOrderReturnReasonBo bo, PageQuery pageQuery) {
        return omsOrderReturnReasonService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出退货原因列表
     */
    @SaCheckPermission("order:orderReturnReason:export")
    @Log(title = "退货原因", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(OmsOrderReturnReasonBo bo, HttpServletResponse response) {
        List<OmsOrderReturnReasonVo> list = omsOrderReturnReasonService.queryList(bo);
        ExcelUtil.exportExcel(list, "退货原因", OmsOrderReturnReasonVo.class, response);
    }

    /**
     * 获取退货原因详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("order:orderReturnReason:query")
    @GetMapping("/{id}")
    public R<OmsOrderReturnReasonVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(omsOrderReturnReasonService.queryById(id));
    }

    /**
     * 新增退货原因
     */
    @SaCheckPermission("order:orderReturnReason:add")
    @Log(title = "退货原因", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody OmsOrderReturnReasonBo bo) {
        return toAjax(omsOrderReturnReasonService.insertByBo(bo));
    }

    /**
     * 修改退货原因
     */
    @SaCheckPermission("order:orderReturnReason:edit")
    @Log(title = "退货原因", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody OmsOrderReturnReasonBo bo) {
        return toAjax(omsOrderReturnReasonService.updateByBo(bo));
    }

    /**
     * 删除退货原因
     *
     * @param ids 主键串
     */
    @SaCheckPermission("order:orderReturnReason:remove")
    @Log(title = "退货原因", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(omsOrderReturnReasonService.deleteWithValidByIds(List.of(ids), true));
    }
}
