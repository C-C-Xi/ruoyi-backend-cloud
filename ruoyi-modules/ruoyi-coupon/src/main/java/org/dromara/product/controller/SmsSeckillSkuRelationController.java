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
import org.dromara.product.domain.vo.SmsSeckillSkuRelationVo;
import org.dromara.product.domain.bo.SmsSeckillSkuRelationBo;
import org.dromara.product.service.ISmsSeckillSkuRelationService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 秒杀活动商品关联
 * 前端访问路由地址为:/product/seckillSkuRelation
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/seckillSkuRelation")
public class SmsSeckillSkuRelationController extends BaseController {

    private final ISmsSeckillSkuRelationService smsSeckillSkuRelationService;

    /**
     * 查询秒杀活动商品关联列表
     */
    @SaCheckPermission("product:seckillSkuRelation:list")
    @GetMapping("/list")
    public TableDataInfo<SmsSeckillSkuRelationVo> list(SmsSeckillSkuRelationBo bo, PageQuery pageQuery) {
        return smsSeckillSkuRelationService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出秒杀活动商品关联列表
     */
    @SaCheckPermission("product:seckillSkuRelation:export")
    @Log(title = "秒杀活动商品关联", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(SmsSeckillSkuRelationBo bo, HttpServletResponse response) {
        List<SmsSeckillSkuRelationVo> list = smsSeckillSkuRelationService.queryList(bo);
        ExcelUtil.exportExcel(list, "秒杀活动商品关联", SmsSeckillSkuRelationVo.class, response);
    }

    /**
     * 获取秒杀活动商品关联详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("product:seckillSkuRelation:query")
    @GetMapping("/{id}")
    public R<SmsSeckillSkuRelationVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(smsSeckillSkuRelationService.queryById(id));
    }

    /**
     * 新增秒杀活动商品关联
     */
    @SaCheckPermission("product:seckillSkuRelation:add")
    @Log(title = "秒杀活动商品关联", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody SmsSeckillSkuRelationBo bo) {
        return toAjax(smsSeckillSkuRelationService.insertByBo(bo));
    }

    /**
     * 修改秒杀活动商品关联
     */
    @SaCheckPermission("product:seckillSkuRelation:edit")
    @Log(title = "秒杀活动商品关联", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SmsSeckillSkuRelationBo bo) {
        return toAjax(smsSeckillSkuRelationService.updateByBo(bo));
    }

    /**
     * 删除秒杀活动商品关联
     *
     * @param ids 主键串
     */
    @SaCheckPermission("product:seckillSkuRelation:remove")
    @Log(title = "秒杀活动商品关联", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(smsSeckillSkuRelationService.deleteWithValidByIds(List.of(ids), true));
    }
}
