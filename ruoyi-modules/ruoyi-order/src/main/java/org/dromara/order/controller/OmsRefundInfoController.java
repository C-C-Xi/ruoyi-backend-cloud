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
import org.dromara.order.domain.vo.OmsRefundInfoVo;
import org.dromara.order.domain.bo.OmsRefundInfoBo;
import org.dromara.order.service.IOmsRefundInfoService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 退款信息
 * 前端访问路由地址为:/order/refundInfo
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/refundInfo")
public class OmsRefundInfoController extends BaseController {

    private final IOmsRefundInfoService omsRefundInfoService;

    /**
     * 查询退款信息列表
     */
    @SaCheckPermission("order:refundInfo:list")
    @GetMapping("/list")
    public TableDataInfo<OmsRefundInfoVo> list(OmsRefundInfoBo bo, PageQuery pageQuery) {
        return omsRefundInfoService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出退款信息列表
     */
    @SaCheckPermission("order:refundInfo:export")
    @Log(title = "退款信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(OmsRefundInfoBo bo, HttpServletResponse response) {
        List<OmsRefundInfoVo> list = omsRefundInfoService.queryList(bo);
        ExcelUtil.exportExcel(list, "退款信息", OmsRefundInfoVo.class, response);
    }

    /**
     * 获取退款信息详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("order:refundInfo:query")
    @GetMapping("/{id}")
    public R<OmsRefundInfoVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(omsRefundInfoService.queryById(id));
    }

    /**
     * 新增退款信息
     */
    @SaCheckPermission("order:refundInfo:add")
    @Log(title = "退款信息", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody OmsRefundInfoBo bo) {
        return toAjax(omsRefundInfoService.insertByBo(bo));
    }

    /**
     * 修改退款信息
     */
    @SaCheckPermission("order:refundInfo:edit")
    @Log(title = "退款信息", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody OmsRefundInfoBo bo) {
        return toAjax(omsRefundInfoService.updateByBo(bo));
    }

    /**
     * 删除退款信息
     *
     * @param ids 主键串
     */
    @SaCheckPermission("order:refundInfo:remove")
    @Log(title = "退款信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(omsRefundInfoService.deleteWithValidByIds(List.of(ids), true));
    }
}
