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
import org.dromara.product.domain.bo.SmsCouponSpuCategoryRelationBo;
import org.dromara.product.domain.vo.SmsCouponSpuCategoryRelationVo;
import org.dromara.product.domain.SmsCouponSpuCategoryRelation;
import org.dromara.product.mapper.SmsCouponSpuCategoryRelationMapper;
import org.dromara.product.service.ISmsCouponSpuCategoryRelationService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 优惠券分类关联Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class SmsCouponSpuCategoryRelationServiceImpl implements ISmsCouponSpuCategoryRelationService {

    private final SmsCouponSpuCategoryRelationMapper baseMapper;

    /**
     * 查询优惠券分类关联
     *
     * @param id 主键
     * @return 优惠券分类关联
     */
    @Override
    public SmsCouponSpuCategoryRelationVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询优惠券分类关联列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 优惠券分类关联分页列表
     */
    @Override
    public TableDataInfo<SmsCouponSpuCategoryRelationVo> queryPageList(SmsCouponSpuCategoryRelationBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SmsCouponSpuCategoryRelation> lqw = buildQueryWrapper(bo);
        Page<SmsCouponSpuCategoryRelationVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的优惠券分类关联列表
     *
     * @param bo 查询条件
     * @return 优惠券分类关联列表
     */
    @Override
    public List<SmsCouponSpuCategoryRelationVo> queryList(SmsCouponSpuCategoryRelationBo bo) {
        LambdaQueryWrapper<SmsCouponSpuCategoryRelation> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SmsCouponSpuCategoryRelation> buildQueryWrapper(SmsCouponSpuCategoryRelationBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SmsCouponSpuCategoryRelation> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(SmsCouponSpuCategoryRelation::getId);
        lqw.eq(bo.getCouponId() != null, SmsCouponSpuCategoryRelation::getCouponId, bo.getCouponId());
        lqw.eq(bo.getCategoryId() != null, SmsCouponSpuCategoryRelation::getCategoryId, bo.getCategoryId());
        lqw.like(StringUtils.isNotBlank(bo.getCategoryName()), SmsCouponSpuCategoryRelation::getCategoryName, bo.getCategoryName());
        return lqw;
    }

    /**
     * 新增优惠券分类关联
     *
     * @param bo 优惠券分类关联
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(SmsCouponSpuCategoryRelationBo bo) {
        SmsCouponSpuCategoryRelation add = MapstructUtils.convert(bo, SmsCouponSpuCategoryRelation.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改优惠券分类关联
     *
     * @param bo 优惠券分类关联
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(SmsCouponSpuCategoryRelationBo bo) {
        SmsCouponSpuCategoryRelation update = MapstructUtils.convert(bo, SmsCouponSpuCategoryRelation.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SmsCouponSpuCategoryRelation entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除优惠券分类关联信息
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
