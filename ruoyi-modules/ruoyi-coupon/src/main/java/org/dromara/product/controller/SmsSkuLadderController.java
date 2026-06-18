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
import org.dromara.product.domain.vo.SmsSkuLadderVo;
import org.dromara.product.domain.bo.SmsSkuLadderBo;
import org.dromara.product.service.ISmsSkuLadderService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 商品阶梯价格
 * 前端访问路由地址为:/product/skuLadder
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/skuLadder")
public class SmsSkuLadderController extends BaseController {

    private final ISmsSkuLadderService smsSkuLadderService;

    /**
     * 查询商品阶梯价格列表
     */
    @SaCheckPermission("product:skuLadder:list")
    @GetMapping("/list")
    public TableDataInfo<SmsSkuLadderVo> list(SmsSkuLadderBo bo, PageQuery pageQuery) {
        return smsSkuLadderService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出商品阶梯价格列表
     */
    @SaCheckPermission("product:skuLadder:export")
    @Log(title = "商品阶梯价格", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(SmsSkuLadderBo bo, HttpServletResponse response) {
        List<SmsSkuLadderVo> list = smsSkuLadderService.queryList(bo);
        ExcelUtil.exportExcel(list, "商品阶梯价格", SmsSkuLadderVo.class, response);
    }

    /**
     * 获取商品阶梯价格详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("product:skuLadder:query")
    @GetMapping("/{id}")
    public R<SmsSkuLadderVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(smsSkuLadderService.queryById(id));
    }

    /**
     * 新增商品阶梯价格
     */
    @SaCheckPermission("product:skuLadder:add")
    @Log(title = "商品阶梯价格", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody SmsSkuLadderBo bo) {
        return toAjax(smsSkuLadderService.insertByBo(bo));
    }

    /**
     * 修改商品阶梯价格
     */
    @SaCheckPermission("product:skuLadder:edit")
    @Log(title = "商品阶梯价格", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SmsSkuLadderBo bo) {
        return toAjax(smsSkuLadderService.updateByBo(bo));
    }

    /**
     * 删除商品阶梯价格
     *
     * @param ids 主键串
     */
    @SaCheckPermission("product:skuLadder:remove")
    @Log(title = "商品阶梯价格", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(smsSkuLadderService.deleteWithValidByIds(List.of(ids), true));
    }
}
