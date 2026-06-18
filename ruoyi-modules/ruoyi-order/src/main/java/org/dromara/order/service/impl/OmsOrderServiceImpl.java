package org.dromara.order.service.impl;

import cn.hutool.core.io.FileUtil;
import cn.idev.excel.ExcelWriter;
import cn.idev.excel.FastExcel;
import cn.idev.excel.write.metadata.WriteSheet;
import jakarta.servlet.http.HttpServletResponse;
import org.dromara.common.core.utils.MapstructUtils;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.excel.utils.ExcelUtil;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.dromara.order.domain.bo.OmsOrderBo;
import org.dromara.order.domain.vo.OmsOrderVo;
import org.dromara.order.domain.OmsOrder;
import org.dromara.order.mapper.OmsOrderMapper;
import org.dromara.order.service.IOmsOrderService;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

import static kotlin.reflect.jvm.internal.impl.builtins.StandardNames.FqNames.list;

/**
 * 订单Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class OmsOrderServiceImpl implements IOmsOrderService {

    private final OmsOrderMapper baseMapper;

    /**
     * 查询订单
     *
     * @param id 主键
     * @return 订单
     */
    @Override
    public OmsOrderVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询订单列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 订单分页列表
     */
    @Override
    public TableDataInfo<OmsOrderVo> queryPageList(OmsOrderBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<OmsOrder> lqw = buildQueryWrapper(bo);
        Page<OmsOrderVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的订单列表
     *
     * @param bo 查询条件
     * @return 订单列表
     */
    @Override
    public List<OmsOrderVo> queryList(OmsOrderBo bo) {
        LambdaQueryWrapper<OmsOrder> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<OmsOrder> buildQueryWrapper(OmsOrderBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<OmsOrder> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(OmsOrder::getId);
        lqw.eq(bo.getMemberId() != null, OmsOrder::getMemberId, bo.getMemberId());
        lqw.eq(StringUtils.isNotBlank(bo.getOrderSn()), OmsOrder::getOrderSn, bo.getOrderSn());
        lqw.eq(bo.getCouponId() != null, OmsOrder::getCouponId, bo.getCouponId());
        lqw.like(StringUtils.isNotBlank(bo.getMemberUsername()), OmsOrder::getMemberUsername, bo.getMemberUsername());
        lqw.eq(bo.getTotalAmount() != null, OmsOrder::getTotalAmount, bo.getTotalAmount());
        lqw.eq(bo.getPayAmount() != null, OmsOrder::getPayAmount, bo.getPayAmount());
        lqw.eq(bo.getFreightAmount() != null, OmsOrder::getFreightAmount, bo.getFreightAmount());
        lqw.eq(bo.getPromotionAmount() != null, OmsOrder::getPromotionAmount, bo.getPromotionAmount());
        lqw.eq(bo.getIntegrationAmount() != null, OmsOrder::getIntegrationAmount, bo.getIntegrationAmount());
        lqw.eq(bo.getCouponAmount() != null, OmsOrder::getCouponAmount, bo.getCouponAmount());
        lqw.eq(bo.getDiscountAmount() != null, OmsOrder::getDiscountAmount, bo.getDiscountAmount());
        lqw.eq(bo.getPayType() != null, OmsOrder::getPayType, bo.getPayType());
        lqw.eq(bo.getSourceType() != null, OmsOrder::getSourceType, bo.getSourceType());
        lqw.eq(bo.getStatus() != null, OmsOrder::getStatus, bo.getStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getDeliveryCompany()), OmsOrder::getDeliveryCompany, bo.getDeliveryCompany());
        lqw.eq(StringUtils.isNotBlank(bo.getDeliverySn()), OmsOrder::getDeliverySn, bo.getDeliverySn());
        lqw.eq(bo.getAutoConfirmDay() != null, OmsOrder::getAutoConfirmDay, bo.getAutoConfirmDay());
        lqw.eq(bo.getIntegration() != null, OmsOrder::getIntegration, bo.getIntegration());
        lqw.eq(bo.getGrowth() != null, OmsOrder::getGrowth, bo.getGrowth());
        lqw.eq(bo.getBillType() != null, OmsOrder::getBillType, bo.getBillType());
        lqw.eq(StringUtils.isNotBlank(bo.getBillHeader()), OmsOrder::getBillHeader, bo.getBillHeader());
        lqw.eq(StringUtils.isNotBlank(bo.getBillContent()), OmsOrder::getBillContent, bo.getBillContent());
        lqw.eq(StringUtils.isNotBlank(bo.getBillReceiverPhone()), OmsOrder::getBillReceiverPhone, bo.getBillReceiverPhone());
        lqw.eq(StringUtils.isNotBlank(bo.getBillReceiverEmail()), OmsOrder::getBillReceiverEmail, bo.getBillReceiverEmail());
        lqw.like(StringUtils.isNotBlank(bo.getReceiverName()), OmsOrder::getReceiverName, bo.getReceiverName());
        lqw.eq(StringUtils.isNotBlank(bo.getReceiverPhone()), OmsOrder::getReceiverPhone, bo.getReceiverPhone());
        lqw.eq(StringUtils.isNotBlank(bo.getReceiverPostCode()), OmsOrder::getReceiverPostCode, bo.getReceiverPostCode());
        lqw.eq(StringUtils.isNotBlank(bo.getReceiverProvince()), OmsOrder::getReceiverProvince, bo.getReceiverProvince());
        lqw.eq(StringUtils.isNotBlank(bo.getReceiverCity()), OmsOrder::getReceiverCity, bo.getReceiverCity());
        lqw.eq(StringUtils.isNotBlank(bo.getReceiverRegion()), OmsOrder::getReceiverRegion, bo.getReceiverRegion());
        lqw.eq(StringUtils.isNotBlank(bo.getReceiverDetailAddress()), OmsOrder::getReceiverDetailAddress, bo.getReceiverDetailAddress());
        lqw.eq(StringUtils.isNotBlank(bo.getNote()), OmsOrder::getNote, bo.getNote());
        lqw.eq(bo.getConfirmStatus() != null, OmsOrder::getConfirmStatus, bo.getConfirmStatus());
        lqw.eq(bo.getDeleteStatus() != null, OmsOrder::getDeleteStatus, bo.getDeleteStatus());
        lqw.eq(bo.getUseIntegration() != null, OmsOrder::getUseIntegration, bo.getUseIntegration());
        lqw.eq(bo.getPaymentTime() != null, OmsOrder::getPaymentTime, bo.getPaymentTime());
        lqw.eq(bo.getDeliveryTime() != null, OmsOrder::getDeliveryTime, bo.getDeliveryTime());
        lqw.eq(bo.getReceiveTime() != null, OmsOrder::getReceiveTime, bo.getReceiveTime());
        lqw.eq(bo.getCommentTime() != null, OmsOrder::getCommentTime, bo.getCommentTime());
        lqw.eq(bo.getModifyTime() != null, OmsOrder::getModifyTime, bo.getModifyTime());
        return lqw;
    }

    /**
     * 新增订单
     *
     * @param bo 订单
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(OmsOrderBo bo) {
        OmsOrder add = MapstructUtils.convert(bo, OmsOrder.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改订单
     *
     * @param bo 订单
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(OmsOrderBo bo) {
        OmsOrder update = MapstructUtils.convert(bo, OmsOrder.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(OmsOrder entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除订单信息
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
