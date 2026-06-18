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
import org.dromara.product.domain.vo.SmsSeckillSkuNoticeVo;
import org.dromara.product.domain.bo.SmsSeckillSkuNoticeBo;
import org.dromara.product.service.ISmsSeckillSkuNoticeService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 秒杀商品通知订阅
 * 前端访问路由地址为:/product/seckillSkuNotice
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/seckillSkuNotice")
public class SmsSeckillSkuNoticeController extends BaseController {

    private final ISmsSeckillSkuNoticeService smsSeckillSkuNoticeService;

    /**
     * 查询秒杀商品通知订阅列表
     */
    @SaCheckPermission("product:seckillSkuNotice:list")
    @GetMapping("/list")
    public TableDataInfo<SmsSeckillSkuNoticeVo> list(SmsSeckillSkuNoticeBo bo, PageQuery pageQuery) {
        return smsSeckillSkuNoticeService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出秒杀商品通知订阅列表
     */
    @SaCheckPermission("product:seckillSkuNotice:export")
    @Log(title = "秒杀商品通知订阅", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(SmsSeckillSkuNoticeBo bo, HttpServletResponse response) {
        List<SmsSeckillSkuNoticeVo> list = smsSeckillSkuNoticeService.queryList(bo);
        ExcelUtil.exportExcel(list, "秒杀商品通知订阅", SmsSeckillSkuNoticeVo.class, response);
    }

    /**
     * 获取秒杀商品通知订阅详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("product:seckillSkuNotice:query")
    @GetMapping("/{id}")
    public R<SmsSeckillSkuNoticeVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(smsSeckillSkuNoticeService.queryById(id));
    }

    /**
     * 新增秒杀商品通知订阅
     */
    @SaCheckPermission("product:seckillSkuNotice:add")
    @Log(title = "秒杀商品通知订阅", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody SmsSeckillSkuNoticeBo bo) {
        return toAjax(smsSeckillSkuNoticeService.insertByBo(bo));
    }

    /**
     * 修改秒杀商品通知订阅
     */
    @SaCheckPermission("product:seckillSkuNotice:edit")
    @Log(title = "秒杀商品通知订阅", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SmsSeckillSkuNoticeBo bo) {
        return toAjax(smsSeckillSkuNoticeService.updateByBo(bo));
    }

    /**
     * 删除秒杀商品通知订阅
     *
     * @param ids 主键串
     */
    @SaCheckPermission("product:seckillSkuNotice:remove")
    @Log(title = "秒杀商品通知订阅", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(smsSeckillSkuNoticeService.deleteWithValidByIds(List.of(ids), true));
    }
}
