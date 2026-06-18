package org.dromara.product.service.impl;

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
import org.dromara.product.domain.bo.SmsCouponHistoryBo;
import org.dromara.product.domain.vo.SmsCouponHistoryVo;
import org.dromara.product.domain.SmsCouponHistory;
import org.dromara.product.mapper.SmsCouponHistoryMapper;
import org.dromara.product.service.ISmsCouponHistoryService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 优惠券领取历史记录Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class SmsCouponHistoryServiceImpl implements ISmsCouponHistoryService {

    private final SmsCouponHistoryMapper baseMapper;

    /**
     * 查询优惠券领取历史记录
     *
     * @param id 主键
     * @return 优惠券领取历史记录
     */
    @Override
    public SmsCouponHistoryVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询优惠券领取历史记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 优惠券领取历史记录分页列表
     */
    @Override
    public TableDataInfo<SmsCouponHistoryVo> queryPageList(SmsCouponHistoryBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SmsCouponHistory> lqw = buildQueryWrapper(bo);
        Page<SmsCouponHistoryVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的优惠券领取历史记录列表
     *
     * @param bo 查询条件
     * @return 优惠券领取历史记录列表
     */
    @Override
    public List<SmsCouponHistoryVo> queryList(SmsCouponHistoryBo bo) {
        LambdaQueryWrapper<SmsCouponHistory> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SmsCouponHistory> buildQueryWrapper(SmsCouponHistoryBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SmsCouponHistory> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(SmsCouponHistory::getId);
        lqw.eq(bo.getCouponId() != null, SmsCouponHistory::getCouponId, bo.getCouponId());
        lqw.eq(bo.getMemberId() != null, SmsCouponHistory::getMemberId, bo.getMemberId());
        lqw.like(StringUtils.isNotBlank(bo.getMemberNickName()), SmsCouponHistory::getMemberNickName, bo.getMemberNickName());
        lqw.eq(bo.getGetType() != null, SmsCouponHistory::getGetType, bo.getGetType());
        lqw.eq(bo.getUseType() != null, SmsCouponHistory::getUseType, bo.getUseType());
        lqw.eq(bo.getUseTime() != null, SmsCouponHistory::getUseTime, bo.getUseTime());
        lqw.eq(bo.getOrderId() != null, SmsCouponHistory::getOrderId, bo.getOrderId());
        lqw.eq(bo.getOrderSn() != null, SmsCouponHistory::getOrderSn, bo.getOrderSn());
        return lqw;
    }

    /**
     * 新增优惠券领取历史记录
     *
     * @param bo 优惠券领取历史记录
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(SmsCouponHistoryBo bo) {
        SmsCouponHistory add = MapstructUtils.convert(bo, SmsCouponHistory.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改优惠券领取历史记录
     *
     * @param bo 优惠券领取历史记录
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(SmsCouponHistoryBo bo) {
        SmsCouponHistory update = MapstructUtils.convert(bo, SmsCouponHistory.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SmsCouponHistory entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除优惠券领取历史记录信息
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
