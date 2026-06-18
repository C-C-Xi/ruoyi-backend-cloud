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
import org.dromara.product.domain.vo.SmsMemberPriceVo;
import org.dromara.product.domain.bo.SmsMemberPriceBo;
import org.dromara.product.service.ISmsMemberPriceService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 商品会员价格
 * 前端访问路由地址为:/product/memberPrice
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/memberPrice")
public class SmsMemberPriceController extends BaseController {

    private final ISmsMemberPriceService smsMemberPriceService;

    /**
     * 查询商品会员价格列表
     */
    @SaCheckPermission("product:memberPrice:list")
    @GetMapping("/list")
    public TableDataInfo<SmsMemberPriceVo> list(SmsMemberPriceBo bo, PageQuery pageQuery) {
        return smsMemberPriceService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出商品会员价格列表
     */
    @SaCheckPermission("product:memberPrice:export")
    @Log(title = "商品会员价格", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(SmsMemberPriceBo bo, HttpServletResponse response) {
        List<SmsMemberPriceVo> list = smsMemberPriceService.queryList(bo);
        ExcelUtil.exportExcel(list, "商品会员价格", SmsMemberPriceVo.class, response);
    }

    /**
     * 获取商品会员价格详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("product:memberPrice:query")
    @GetMapping("/{id}")
    public R<SmsMemberPriceVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(smsMemberPriceService.queryById(id));
    }

    /**
     * 新增商品会员价格
     */
    @SaCheckPermission("product:memberPrice:add")
    @Log(title = "商品会员价格", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody SmsMemberPriceBo bo) {
        return toAjax(smsMemberPriceService.insertByBo(bo));
    }

    /**
     * 修改商品会员价格
     */
    @SaCheckPermission("product:memberPrice:edit")
    @Log(title = "商品会员价格", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody SmsMemberPriceBo bo) {
        return toAjax(smsMemberPriceService.updateByBo(bo));
    }

    /**
     * 删除商品会员价格
     *
     * @param ids 主键串
     */
    @SaCheckPermission("product:memberPrice:remove")
    @Log(title = "商品会员价格", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(smsMemberPriceService.deleteWithValidByIds(List.of(ids), true));
    }
}
