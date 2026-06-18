package org.dromara.product.controller;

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
import org.dromara.product.domain.vo.SmsSeckillSessionVo;
import org.dromara.product.domain.bo.SmsSeckillSessionBo;
import org.dromara.product.service.ISmsSeckillSessionService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 秒杀活动场次
 * 前端访问路由地址为:/product/seckillSession
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/seckillSession")
public class SmsSeckillSessionController extends BaseController {

    private final ISmsSeckillSessionService smsSeckillSessionService;

    /**
     * 查询秒杀活动场次列表
     */
    @SaCheckPermission("product:seckillSession:list")
    @GetMapping("/list")
    public TableDataInfo<SmsSeckillSessionVo> list(SmsSeckillSessionBo bo, PageQuery pageQuery) {
        return smsSeckillSessionService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出秒杀活动场次列表
     */
    @SaCheckPermission("product:seckillSession:export")
    @Log(title = "秒杀活动场次", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(SmsSeckillSessionBo bo, HttpServletResponse response) {
        List<SmsSeckillSessionVo> list = smsSeckillSessionService.queryList(bo);
        ExcelUtil.exportExcel(list, "秒杀活动场次", SmsSeckillSessionVo.class, response);
    }

    /**
     * 获取秒杀活动场次详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("product:seckillSession:query")
    @GetMapping("/{id}")
    public R<SmsSeckillSessionVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(smsSeckillSessionService.queryById(id));
    }

    /**
     * 新增秒杀活动场次
     */
    @SaCheckPermission("product:seckillSession:add")
    @Log(title = "秒杀活动场次", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody SmsSeckillSessionBo bo) {
        return toAjax(smsSeckillSessionService.insertByBo(bo));
    }

    /**
     * 修改秒杀活动场次
     */
    @SaCheckPermission("product:seckillSession:edit")
    @Log(title = "秒杀活动场次", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SmsSeckillSessionBo bo) {
        return toAjax(smsSeckillSessionService.updateByBo(bo));
    }

    /**
     * 删除秒杀活动场次
     *
     * @param ids 主键串
     */
    @SaCheckPermission("product:seckillSession:remove")
    @Log(title = "秒杀活动场次", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(smsSeckillSessionService.deleteWithValidByIds(List.of(ids), true));
    }
}
