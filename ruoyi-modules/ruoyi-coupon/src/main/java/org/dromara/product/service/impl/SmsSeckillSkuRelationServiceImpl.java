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
import org.dromara.product.domain.bo.SmsSeckillSkuRelationBo;
import org.dromara.product.domain.vo.SmsSeckillSkuRelationVo;
import org.dromara.product.domain.SmsSeckillSkuRelation;
import org.dromara.product.mapper.SmsSeckillSkuRelationMapper;
import org.dromara.product.service.ISmsSeckillSkuRelationService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 秒杀活动商品关联Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class SmsSeckillSkuRelationServiceImpl implements ISmsSeckillSkuRelationService {

    private final SmsSeckillSkuRelationMapper baseMapper;

    /**
     * 查询秒杀活动商品关联
     *
     * @param id 主键
     * @return 秒杀活动商品关联
     */
    @Override
    public SmsSeckillSkuRelationVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询秒杀活动商品关联列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 秒杀活动商品关联分页列表
     */
    @Override
    public TableDataInfo<SmsSeckillSkuRelationVo> queryPageList(SmsSeckillSkuRelationBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SmsSeckillSkuRelation> lqw = buildQueryWrapper(bo);
        Page<SmsSeckillSkuRelationVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的秒杀活动商品关联列表
     *
     * @param bo 查询条件
     * @return 秒杀活动商品关联列表
     */
    @Override
    public List<SmsSeckillSkuRelationVo> queryList(SmsSeckillSkuRelationBo bo) {
        LambdaQueryWrapper<SmsSeckillSkuRelation> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SmsSeckillSkuRelation> buildQueryWrapper(SmsSeckillSkuRelationBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SmsSeckillSkuRelation> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(SmsSeckillSkuRelation::getId);
        lqw.eq(bo.getPromotionId() != null, SmsSeckillSkuRelation::getPromotionId, bo.getPromotionId());
        lqw.eq(bo.getPromotionSessionId() != null, SmsSeckillSkuRelation::getPromotionSessionId, bo.getPromotionSessionId());
        lqw.eq(bo.getSkuId() != null, SmsSeckillSkuRelation::getSkuId, bo.getSkuId());
        lqw.eq(bo.getSeckillPrice() != null, SmsSeckillSkuRelation::getSeckillPrice, bo.getSeckillPrice());
        lqw.eq(bo.getSeckillCount() != null, SmsSeckillSkuRelation::getSeckillCount, bo.getSeckillCount());
        lqw.eq(bo.getSeckillLimit() != null, SmsSeckillSkuRelation::getSeckillLimit, bo.getSeckillLimit());
        lqw.eq(bo.getSeckillSort() != null, SmsSeckillSkuRelation::getSeckillSort, bo.getSeckillSort());
        return lqw;
    }

    /**
     * 新增秒杀活动商品关联
     *
     * @param bo 秒杀活动商品关联
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(SmsSeckillSkuRelationBo bo) {
        SmsSeckillSkuRelation add = MapstructUtils.convert(bo, SmsSeckillSkuRelation.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改秒杀活动商品关联
     *
     * @param bo 秒杀活动商品关联
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(SmsSeckillSkuRelationBo bo) {
        SmsSeckillSkuRelation update = MapstructUtils.convert(bo, SmsSeckillSkuRelation.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SmsSeckillSkuRelation entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除秒杀活动商品关联信息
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
