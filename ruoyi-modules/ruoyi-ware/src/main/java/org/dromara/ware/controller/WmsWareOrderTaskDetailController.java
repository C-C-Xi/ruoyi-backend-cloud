package org.dromara.ware.controller;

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
import org.dromara.ware.domain.vo.WmsWareOrderTaskDetailVo;
import org.dromara.ware.domain.bo.WmsWareOrderTaskDetailBo;
import org.dromara.ware.service.IWmsWareOrderTaskDetailService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 库存工作单
 * 前端访问路由地址为:/ware/wareOrderTaskDetail
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/wareOrderTaskDetail")
public class WmsWareOrderTaskDetailController extends BaseController {

    private final IWmsWareOrderTaskDetailService wmsWareOrderTaskDetailService;

    /**
     * 查询库存工作单列表
     */
    @SaCheckPermission("ware:wareOrderTaskDetail:list")
    @GetMapping("/list")
    public TableDataInfo<WmsWareOrderTaskDetailVo> list(WmsWareOrderTaskDetailBo bo, PageQuery pageQuery) {
        return wmsWareOrderTaskDetailService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出库存工作单列表
     */
    @SaCheckPermission("ware:wareOrderTaskDetail:export")
    @Log(title = "库存工作单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(WmsWareOrderTaskDetailBo bo, HttpServletResponse response) {
        List<WmsWareOrderTaskDetailVo> list = wmsWareOrderTaskDetailService.queryList(bo);
        ExcelUtil.exportExcel(list, "库存工作单", WmsWareOrderTaskDetailVo.class, response);
    }

    /**
     * 获取库存工作单详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("ware:wareOrderTaskDetail:query")
    @GetMapping("/{id}")
    public R<WmsWareOrderTaskDetailVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(wmsWareOrderTaskDetailService.queryById(id));
    }

    /**
     * 新增库存工作单
     */
    @SaCheckPermission("ware:wareOrderTaskDetail:add")
    @Log(title = "库存工作单", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody WmsWareOrderTaskDetailBo bo) {
        return toAjax(wmsWareOrderTaskDetailService.insertByBo(bo));
    }

    /**
     * 修改库存工作单
     */
    @SaCheckPermission("ware:wareOrderTaskDetail:edit")
    @Log(title = "库存工作单", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody WmsWareOrderTaskDetailBo bo) {
        return toAjax(wmsWareOrderTaskDetailService.updateByBo(bo));
    }

    /**
     * 删除库存工作单
     *
     * @param ids 主键串
     */
    @SaCheckPermission("ware:wareOrderTaskDetail:remove")
    @Log(title = "库存工作单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(wmsWareOrderTaskDetailService.deleteWithValidByIds(List.of(ids), true));
    }
}
