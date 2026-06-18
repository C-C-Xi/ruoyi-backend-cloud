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
import org.dromara.order.domain.bo.OmsPaymentInfoBo;
import org.dromara.order.domain.vo.OmsPaymentInfoVo;
import org.dromara.order.domain.OmsPaymentInfo;
import org.dromara.order.mapper.OmsPaymentInfoMapper;
import org.dromara.order.service.IOmsPaymentInfoService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 支付信息Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class OmsPaymentInfoServiceImpl implements IOmsPaymentInfoService {

    private final OmsPaymentInfoMapper baseMapper;

    /**
     * 查询支付信息
     *
     * @param id 主键
     * @return 支付信息
     */
    @Override
    public OmsPaymentInfoVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询支付信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 支付信息分页列表
     */
    @Override
    public TableDataInfo<OmsPaymentInfoVo> queryPageList(OmsPaymentInfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<OmsPaymentInfo> lqw = buildQueryWrapper(bo);
        Page<OmsPaymentInfoVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的支付信息列表
     *
     * @param bo 查询条件
     * @return 支付信息列表
     */
    @Override
    public List<OmsPaymentInfoVo> queryList(OmsPaymentInfoBo bo) {
        LambdaQueryWrapper<OmsPaymentInfo> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<OmsPaymentInfo> buildQueryWrapper(OmsPaymentInfoBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<OmsPaymentInfo> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(OmsPaymentInfo::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getOrderSn()), OmsPaymentInfo::getOrderSn, bo.getOrderSn());
        lqw.eq(bo.getOrderId() != null, OmsPaymentInfo::getOrderId, bo.getOrderId());
        lqw.eq(StringUtils.isNotBlank(bo.getAlipayTradeNo()), OmsPaymentInfo::getAlipayTradeNo, bo.getAlipayTradeNo());
        lqw.eq(bo.getTotalAmount() != null, OmsPaymentInfo::getTotalAmount, bo.getTotalAmount());
        lqw.eq(StringUtils.isNotBlank(bo.getSubject()), OmsPaymentInfo::getSubject, bo.getSubject());
        lqw.eq(StringUtils.isNotBlank(bo.getPaymentStatus()), OmsPaymentInfo::getPaymentStatus, bo.getPaymentStatus());
        lqw.eq(bo.getConfirmTime() != null, OmsPaymentInfo::getConfirmTime, bo.getConfirmTime());
        lqw.eq(StringUtils.isNotBlank(bo.getCallbackContent()), OmsPaymentInfo::getCallbackContent, bo.getCallbackContent());
        lqw.eq(bo.getCallbackTime() != null, OmsPaymentInfo::getCallbackTime, bo.getCallbackTime());
        return lqw;
    }

    /**
     * 新增支付信息
     *
     * @param bo 支付信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(OmsPaymentInfoBo bo) {
        OmsPaymentInfo add = MapstructUtils.convert(bo, OmsPaymentInfo.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改支付信息
     *
     * @param bo 支付信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(OmsPaymentInfoBo bo) {
        OmsPaymentInfo update = MapstructUtils.convert(bo, OmsPaymentInfo.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(OmsPaymentInfo entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除支付信息信息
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
