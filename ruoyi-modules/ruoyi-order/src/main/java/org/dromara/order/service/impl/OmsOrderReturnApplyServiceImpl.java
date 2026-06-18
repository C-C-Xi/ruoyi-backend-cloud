package org.dromara.order.service.impl;

import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.dromara.order.domain.bo.OmsOrderReturnApplyBo;
import org.dromara.order.domain.vo.OmsOrderReturnApplyVo;
import org.dromara.order.domain.OmsOrderReturnApply;
import org.dromara.order.mapper.OmsOrderReturnApplyMapper;
import org.dromara.order.service.IOmsOrderReturnApplyService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 订单退货申请Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class OmsOrderReturnApplyServiceImpl implements IOmsOrderReturnApplyService {

    private final OmsOrderReturnApplyMapper baseMapper;

    /**
     * 查询订单退货申请
     *
     * @param id 主键
     * @return 订单退货申请
     */
    @Override
    public OmsOrderReturnApplyVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询订单退货申请列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 订单退货申请分页列表
     */
    @Override
    public TableDataInfo<OmsOrderReturnApplyVo> queryPageList(OmsOrderReturnApplyBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<OmsOrderReturnApply> lqw = buildQueryWrapper(bo);
        Page<OmsOrderReturnApplyVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的订单退货申请列表
     *
     * @param bo 查询条件
     * @return 订单退货申请列表
     */
    @Override
    public List<OmsOrderReturnApplyVo> queryList(OmsOrderReturnApplyBo bo) {
        LambdaQueryWrapper<OmsOrderReturnApply> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<OmsOrderReturnApply> buildQueryWrapper(OmsOrderReturnApplyBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<OmsOrderReturnApply> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(OmsOrderReturnApply::getId);
        lqw.eq(bo.getOrderId() != null, OmsOrderReturnApply::getOrderId, bo.getOrderId());
        lqw.eq(bo.getSkuId() != null, OmsOrderReturnApply::getSkuId, bo.getSkuId());
        lqw.eq(StringUtils.isNotBlank(bo.getOrderSn()), OmsOrderReturnApply::getOrderSn, bo.getOrderSn());
        lqw.like(StringUtils.isNotBlank(bo.getMemberUsername()), OmsOrderReturnApply::getMemberUsername, bo.getMemberUsername());
        lqw.eq(bo.getReturnAmount() != null, OmsOrderReturnApply::getReturnAmount, bo.getReturnAmount());
        lqw.like(StringUtils.isNotBlank(bo.getReturnName()), OmsOrderReturnApply::getReturnName, bo.getReturnName());
        lqw.eq(StringUtils.isNotBlank(bo.getReturnPhone()), OmsOrderReturnApply::getReturnPhone, bo.getReturnPhone());
        lqw.eq(bo.getStatus() != null, OmsOrderReturnApply::getStatus, bo.getStatus());
        lqw.eq(bo.getHandleTime() != null, OmsOrderReturnApply::getHandleTime, bo.getHandleTime());
        lqw.eq(StringUtils.isNotBlank(bo.getSkuImg()), OmsOrderReturnApply::getSkuImg, bo.getSkuImg());
        lqw.like(StringUtils.isNotBlank(bo.getSkuName()), OmsOrderReturnApply::getSkuName, bo.getSkuName());
        lqw.eq(StringUtils.isNotBlank(bo.getSkuBrand()), OmsOrderReturnApply::getSkuBrand, bo.getSkuBrand());
        lqw.eq(StringUtils.isNotBlank(bo.getSkuAttrsVals()), OmsOrderReturnApply::getSkuAttrsVals, bo.getSkuAttrsVals());
        lqw.eq(bo.getSkuCount() != null, OmsOrderReturnApply::getSkuCount, bo.getSkuCount());
        lqw.eq(bo.getSkuPrice() != null, OmsOrderReturnApply::getSkuPrice, bo.getSkuPrice());
        lqw.eq(bo.getSkuRealPrice() != null, OmsOrderReturnApply::getSkuRealPrice, bo.getSkuRealPrice());
        lqw.eq(StringUtils.isNotBlank(bo.getReason()), OmsOrderReturnApply::getReason, bo.getReason());
        lqw.eq(StringUtils.isNotBlank(bo.getDescription述()), OmsOrderReturnApply::getDescription述, bo.getDescription述());
        lqw.eq(StringUtils.isNotBlank(bo.getDescPics()), OmsOrderReturnApply::getDescPics, bo.getDescPics());
        lqw.eq(StringUtils.isNotBlank(bo.getHandleNote()), OmsOrderReturnApply::getHandleNote, bo.getHandleNote());
        lqw.eq(StringUtils.isNotBlank(bo.getHandleMan()), OmsOrderReturnApply::getHandleMan, bo.getHandleMan());
        lqw.eq(StringUtils.isNotBlank(bo.getReceiveMan()), OmsOrderReturnApply::getReceiveMan, bo.getReceiveMan());
        lqw.eq(bo.getReceiveTime() != null, OmsOrderReturnApply::getReceiveTime, bo.getReceiveTime());
        lqw.eq(StringUtils.isNotBlank(bo.getReceiveNote()), OmsOrderReturnApply::getReceiveNote, bo.getReceiveNote());
        lqw.eq(StringUtils.isNotBlank(bo.getReceivePhone()), OmsOrderReturnApply::getReceivePhone, bo.getReceivePhone());
        lqw.eq(StringUtils.isNotBlank(bo.getCompanyAddress()), OmsOrderReturnApply::getCompanyAddress, bo.getCompanyAddress());
        return lqw;
    }

    /**
     * 新增订单退货申请
     *
     * @param bo 订单退货申请
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(OmsOrderReturnApplyBo bo) {
        OmsOrderReturnApply add = MapstructUtils.convert(bo, OmsOrderReturnApply.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改订单退货申请
     *
     * @param bo 订单退货申请
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(OmsOrderReturnApplyBo bo) {
        OmsOrderReturnApply update = MapstructUtils.convert(bo, OmsOrderReturnApply.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(OmsOrderReturnApply entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除订单退货申请信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    @Override
    public Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return baseMapper.deleteByIds(ids) > 0;
    }
}
