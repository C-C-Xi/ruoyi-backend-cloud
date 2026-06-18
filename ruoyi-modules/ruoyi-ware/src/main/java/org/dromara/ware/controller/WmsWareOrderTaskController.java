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
import org.dromara.ware.domain.vo.WmsWareOrderTaskVo;
import org.dromara.ware.domain.bo.WmsWareOrderTaskBo;
import org.dromara.ware.service.IWmsWareOrderTaskService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 库存工作单
 * 前端访问路由地址为:/ware/wareOrderTask
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/wareOrderTask")
public class WmsWareOrderTaskController extends BaseController {

    private final IWmsWareOrderTaskService wmsWareOrderTaskService;

    /**
     * 查询库存工作单列表
     */
    @SaCheckPermission("ware:wareOrderTask:list")
    @GetMapping("/list")
    public TableDataInfo<WmsWareOrderTaskVo> list(WmsWareOrderTaskBo bo, PageQuery pageQuery) {
        return wmsWareOrderTaskService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出库存工作单列表
     */
    @SaCheckPermission("ware:wareOrderTask:export")
    @Log(title = "库存工作单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(WmsWareOrderTaskBo bo, HttpServletResponse response) {
        List<WmsWareOrderTaskVo> list = wmsWareOrderTaskService.queryList(bo);
        ExcelUtil.exportExcel(list, "库存工作单", WmsWareOrderTaskVo.class, response);
    }

    /**
     * 获取库存工作单详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("ware:wareOrderTask:query")
    @GetMapping("/{id}")
    public R<WmsWareOrderTaskVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(wmsWareOrderTaskService.queryById(id));
    }

    /**
     * 新增库存工作单
     */
    @SaCheckPermission("ware:wareOrderTask:add")
    @Log(title = "库存工作单", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody WmsWareOrderTaskBo bo) {
        return toAjax(wmsWareOrderTaskService.insertByBo(bo));
    }

    /**
     * 修改库存工作单
     */
    @SaCheckPermission("ware:wareOrderTask:edit")
    @Log(title = "库存工作单", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody WmsWareOrderTaskBo bo) {
        return toAjax(wmsWareOrderTaskService.updateByBo(bo));
    }

    /**
     * 删除库存工作单
     *
     * @param ids 主键串
     */
    @SaCheckPermission("ware:wareOrderTask:remove")
    @Log(title = "库存工作单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(wmsWareOrderTaskService.deleteWithValidByIds(List.of(ids), true));
    }
}
