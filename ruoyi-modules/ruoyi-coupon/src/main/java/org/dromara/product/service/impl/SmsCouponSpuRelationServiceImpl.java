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
import org.dromara.product.domain.bo.SmsCouponSpuRelationBo;
import org.dromara.product.domain.vo.SmsCouponSpuRelationVo;
import org.dromara.product.domain.SmsCouponSpuRelation;
import org.dromara.product.mapper.SmsCouponSpuRelationMapper;
import org.dromara.product.service.ISmsCouponSpuRelationService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 优惠券与产品关联Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class SmsCouponSpuRelationServiceImpl implements ISmsCouponSpuRelationService {

    private final SmsCouponSpuRelationMapper baseMapper;

    /**
     * 查询优惠券与产品关联
     *
     * @param id 主键
     * @return 优惠券与产品关联
     */
    @Override
    public SmsCouponSpuRelationVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询优惠券与产品关联列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 优惠券与产品关联分页列表
     */
    @Override
    public TableDataInfo<SmsCouponSpuRelationVo> queryPageList(SmsCouponSpuRelationBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SmsCouponSpuRelation> lqw = buildQueryWrapper(bo);
        Page<SmsCouponSpuRelationVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的优惠券与产品关联列表
     *
     * @param bo 查询条件
     * @return 优惠券与产品关联列表
     */
    @Override
    public List<SmsCouponSpuRelationVo> queryList(SmsCouponSpuRelationBo bo) {
        LambdaQueryWrapper<SmsCouponSpuRelation> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SmsCouponSpuRelation> buildQueryWrapper(SmsCouponSpuRelationBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SmsCouponSpuRelation> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(SmsCouponSpuRelation::getId);
        lqw.eq(bo.getCouponId() != null, SmsCouponSpuRelation::getCouponId, bo.getCouponId());
        lqw.eq(bo.getSpuId() != null, SmsCouponSpuRelation::getSpuId, bo.getSpuId());
        lqw.like(StringUtils.isNotBlank(bo.getSpuName()), SmsCouponSpuRelation::getSpuName, bo.getSpuName());
        return lqw;
    }

    /**
     * 新增优惠券与产品关联
     *
     * @param bo 优惠券与产品关联
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(SmsCouponSpuRelationBo bo) {
        SmsCouponSpuRelation add = MapstructUtils.convert(bo, SmsCouponSpuRelation.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改优惠券与产品关联
     *
     * @param bo 优惠券与产品关联
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(SmsCouponSpuRelationBo bo) {
        SmsCouponSpuRelation update = MapstructUtils.convert(bo, SmsCouponSpuRelation.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SmsCouponSpuRelation entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除优惠券与产品关联信息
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
