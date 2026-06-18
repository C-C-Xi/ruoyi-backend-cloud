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
import org.dromara.product.domain.bo.SmsCouponBo;
import org.dromara.product.domain.vo.SmsCouponVo;
import org.dromara.product.domain.SmsCoupon;
import org.dromara.product.mapper.SmsCouponMapper;
import org.dromara.product.service.ISmsCouponService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 优惠券信息Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class SmsCouponServiceImpl implements ISmsCouponService {

    private final SmsCouponMapper baseMapper;

    /**
     * 查询优惠券信息
     *
     * @param id 主键
     * @return 优惠券信息
     */
    @Override
    public SmsCouponVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询优惠券信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 优惠券信息分页列表
     */
    @Override
    public TableDataInfo<SmsCouponVo> queryPageList(SmsCouponBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SmsCoupon> lqw = buildQueryWrapper(bo);
        Page<SmsCouponVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的优惠券信息列表
     *
     * @param bo 查询条件
     * @return 优惠券信息列表
     */
    @Override
    public List<SmsCouponVo> queryList(SmsCouponBo bo) {
        LambdaQueryWrapper<SmsCoupon> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SmsCoupon> buildQueryWrapper(SmsCouponBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SmsCoupon> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(SmsCoupon::getId);
        lqw.eq(bo.getCouponType() != null, SmsCoupon::getCouponType, bo.getCouponType());
        lqw.eq(StringUtils.isNotBlank(bo.getCouponImg()), SmsCoupon::getCouponImg, bo.getCouponImg());
        lqw.like(StringUtils.isNotBlank(bo.getCouponName()), SmsCoupon::getCouponName, bo.getCouponName());
        lqw.eq(bo.getNum() != null, SmsCoupon::getNum, bo.getNum());
        lqw.eq(bo.getAmount() != null, SmsCoupon::getAmount, bo.getAmount());
        lqw.eq(bo.getPerLimit() != null, SmsCoupon::getPerLimit, bo.getPerLimit());
        lqw.eq(bo.getMinPoint() != null, SmsCoupon::getMinPoint, bo.getMinPoint());
        lqw.eq(bo.getStartTime() != null, SmsCoupon::getStartTime, bo.getStartTime());
        lqw.eq(bo.getEndTime() != null, SmsCoupon::getEndTime, bo.getEndTime());
        lqw.eq(bo.getUseType() != null, SmsCoupon::getUseType, bo.getUseType());
        lqw.eq(StringUtils.isNotBlank(bo.getNote()), SmsCoupon::getNote, bo.getNote());
        lqw.eq(bo.getPublishCount() != null, SmsCoupon::getPublishCount, bo.getPublishCount());
        lqw.eq(bo.getUseCount() != null, SmsCoupon::getUseCount, bo.getUseCount());
        lqw.eq(bo.getReceiveCount() != null, SmsCoupon::getReceiveCount, bo.getReceiveCount());
        lqw.eq(bo.getEnableStartTime() != null, SmsCoupon::getEnableStartTime, bo.getEnableStartTime());
        lqw.eq(bo.getEnableEndTime() != null, SmsCoupon::getEnableEndTime, bo.getEnableEndTime());
        lqw.eq(StringUtils.isNotBlank(bo.getCode()), SmsCoupon::getCode, bo.getCode());
        lqw.eq(bo.getMemberLevel() != null, SmsCoupon::getMemberLevel, bo.getMemberLevel());
        lqw.eq(bo.getPublish() != null, SmsCoupon::getPublish, bo.getPublish());
        return lqw;
    }

    /**
     * 新增优惠券信息
     *
     * @param bo 优惠券信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(SmsCouponBo bo) {
        SmsCoupon add = MapstructUtils.convert(bo, SmsCoupon.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改优惠券信息
     *
     * @param bo 优惠券信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(SmsCouponBo bo) {
        SmsCoupon update = MapstructUtils.convert(bo, SmsCoupon.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SmsCoupon entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除优惠券信息信息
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
