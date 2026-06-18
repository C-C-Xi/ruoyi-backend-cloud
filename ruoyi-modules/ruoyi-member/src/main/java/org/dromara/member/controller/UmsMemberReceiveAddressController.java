package org.dromara.member.controller;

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
import org.dromara.member.domain.vo.UmsMemberReceiveAddressVo;
import org.dromara.member.domain.bo.UmsMemberReceiveAddressBo;
import org.dromara.member.service.IUmsMemberReceiveAddressService;
import org.dromara.common.mybatis.core.page.TableDataInfo;

/**
 * 会员收货地址
 * 前端访问路由地址为:/member/memberReceiveAddress
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/memberReceiveAddress")
public class UmsMemberReceiveAddressController extends BaseController {

    private final IUmsMemberReceiveAddressService umsMemberReceiveAddressService;

    /**
     * 查询会员收货地址列表
     */
    @SaCheckPermission("member:memberReceiveAddress:list")
    @GetMapping("/list")
    public TableDataInfo<UmsMemberReceiveAddressVo> list(UmsMemberReceiveAddressBo bo, PageQuery pageQuery) {
        return umsMemberReceiveAddressService.queryPageList(bo, pageQuery);
    }

    /**
     * 导出会员收货地址列表
     */
    @SaCheckPermission("member:memberReceiveAddress:export")
    @Log(title = "会员收货地址", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(UmsMemberReceiveAddressBo bo, HttpServletResponse response) {
        List<UmsMemberReceiveAddressVo> list = umsMemberReceiveAddressService.queryList(bo);
        ExcelUtil.exportExcel(list, "会员收货地址", UmsMemberReceiveAddressVo.class, response);
    }

    /**
     * 获取会员收货地址详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("member:memberReceiveAddress:query")
    @GetMapping("/{id}")
    public R<UmsMemberReceiveAddressVo> getInfo(@NotNull(message = "主键不能为空")
                                     @PathVariable("id") Long id) {
        return R.ok(umsMemberReceiveAddressService.queryById(id));
    }

    /**
     * 新增会员收货地址
     */
    @SaCheckPermission("member:memberReceiveAddress:add")
    @Log(title = "会员收货地址", businessType = BusinessType.INSERT)
    @RepeatSubmit()
    @PostMapping()
    public R<Void> add(@Validated(AddGroup.class) @RequestBody UmsMemberReceiveAddressBo bo) {
        return toAjax(umsMemberReceiveAddressService.insertByBo(bo));
    }

    /**
     * 修改会员收货地址
     */
    @SaCheckPermission("member:memberReceiveAddress:edit")
    @Log(title = "会员收货地址", businessType = BusinessType.UPDATE)
    @RepeatSubmit()
    @PutMapping()
    public R<Void> edit(@Validated(EditGroup.class) @RequestBody UmsMemberReceiveAddressBo bo) {
        return toAjax(umsMemberReceiveAddressService.updateByBo(bo));
    }

    /**
     * 删除会员收货地址
     *
     * @param ids 主键串
     */
    @SaCheckPermission("member:memberReceiveAddress:remove")
    @Log(title = "会员收货地址", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R<Void> remove(@NotEmpty(message = "主键不能为空")
                          @PathVariable("ids") Long[] ids) {
        return toAjax(umsMemberReceiveAddressService.deleteWithValidByIds(List.of(ids), true));
    }
}
