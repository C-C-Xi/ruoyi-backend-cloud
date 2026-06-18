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
import org.dromara.order.domain.bo.OmsOrderItemBo;
import org.dromara.order.domain.vo.OmsOrderItemVo;
import org.dromara.order.domain.OmsOrderItem;
import org.dromara.order.mapper.OmsOrderItemMapper;
import org.dromara.order.service.IOmsOrderItemService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 订单项信息Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class OmsOrderItemServiceImpl implements IOmsOrderItemService {

    private final OmsOrderItemMapper baseMapper;

    /**
     * 查询订单项信息
     *
     * @param id 主键
     * @return 订单项信息
     */
    @Override
    public OmsOrderItemVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询订单项信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 订单项信息分页列表
     */
    @Override
    public TableDataInfo<OmsOrderItemVo> queryPageList(OmsOrderItemBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<OmsOrderItem> lqw = buildQueryWrapper(bo);
        Page<OmsOrderItemVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的订单项信息列表
     *
     * @param bo 查询条件
     * @return 订单项信息列表
     */
    @Override
    public List<OmsOrderItemVo> queryList(OmsOrderItemBo bo) {
        LambdaQueryWrapper<OmsOrderItem> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<OmsOrderItem> buildQueryWrapper(OmsOrderItemBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<OmsOrderItem> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(OmsOrderItem::getId);
        lqw.eq(bo.getOrderId() != null, OmsOrderItem::getOrderId, bo.getOrderId());
        lqw.eq(StringUtils.isNotBlank(bo.getOrderSn()), OmsOrderItem::getOrderSn, bo.getOrderSn());
        lqw.eq(bo.getSpuId() != null, OmsOrderItem::getSpuId, bo.getSpuId());
        lqw.like(StringUtils.isNotBlank(bo.getSpuName()), OmsOrderItem::getSpuName, bo.getSpuName());
        lqw.eq(StringUtils.isNotBlank(bo.getSpuPic()), OmsOrderItem::getSpuPic, bo.getSpuPic());
        lqw.eq(StringUtils.isNotBlank(bo.getSpuBrand()), OmsOrderItem::getSpuBrand, bo.getSpuBrand());
        lqw.eq(bo.getCategoryId() != null, OmsOrderItem::getCategoryId, bo.getCategoryId());
        lqw.eq(bo.getSkuId() != null, OmsOrderItem::getSkuId, bo.getSkuId());
        lqw.like(StringUtils.isNotBlank(bo.getSkuName()), OmsOrderItem::getSkuName, bo.getSkuName());
        lqw.eq(StringUtils.isNotBlank(bo.getSkuPic()), OmsOrderItem::getSkuPic, bo.getSkuPic());
        lqw.eq(bo.getSkuPrice() != null, OmsOrderItem::getSkuPrice, bo.getSkuPrice());
        lqw.eq(bo.getSkuQuantity() != null, OmsOrderItem::getSkuQuantity, bo.getSkuQuantity());
        lqw.eq(StringUtils.isNotBlank(bo.getSkuAttrsVals()), OmsOrderItem::getSkuAttrsVals, bo.getSkuAttrsVals());
        lqw.eq(bo.getPromotionAmount() != null, OmsOrderItem::getPromotionAmount, bo.getPromotionAmount());
        lqw.eq(bo.getCouponAmount() != null, OmsOrderItem::getCouponAmount, bo.getCouponAmount());
        lqw.eq(bo.getIntegrationAmount() != null, OmsOrderItem::getIntegrationAmount, bo.getIntegrationAmount());
        lqw.eq(bo.getRealAmount() != null, OmsOrderItem::getRealAmount, bo.getRealAmount());
        lqw.eq(bo.getGiftIntegration() != null, OmsOrderItem::getGiftIntegration, bo.getGiftIntegration());
        lqw.eq(bo.getGiftGrowth() != null, OmsOrderItem::getGiftGrowth, bo.getGiftGrowth());
        return lqw;
    }

    /**
     * 新增订单项信息
     *
     * @param bo 订单项信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(OmsOrderItemBo bo) {
        OmsOrderItem add = MapstructUtils.convert(bo, OmsOrderItem.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改订单项信息
     *
     * @param bo 订单项信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(OmsOrderItemBo bo) {
        OmsOrderItem update = MapstructUtils.convert(bo, OmsOrderItem.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(OmsOrderItem entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除订单项信息信息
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
