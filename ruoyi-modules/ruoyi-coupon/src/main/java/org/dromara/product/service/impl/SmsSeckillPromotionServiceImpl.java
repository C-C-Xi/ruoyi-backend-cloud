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
import org.dromara.product.domain.bo.SmsSeckillPromotionBo;
import org.dromara.product.domain.vo.SmsSeckillPromotionVo;
import org.dromara.product.domain.SmsSeckillPromotion;
import org.dromara.product.mapper.SmsSeckillPromotionMapper;
import org.dromara.product.service.ISmsSeckillPromotionService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 秒杀活动Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class SmsSeckillPromotionServiceImpl implements ISmsSeckillPromotionService {

    private final SmsSeckillPromotionMapper baseMapper;

    /**
     * 查询秒杀活动
     *
     * @param id 主键
     * @return 秒杀活动
     */
    @Override
    public SmsSeckillPromotionVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询秒杀活动列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 秒杀活动分页列表
     */
    @Override
    public TableDataInfo<SmsSeckillPromotionVo> queryPageList(SmsSeckillPromotionBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SmsSeckillPromotion> lqw = buildQueryWrapper(bo);
        Page<SmsSeckillPromotionVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的秒杀活动列表
     *
     * @param bo 查询条件
     * @return 秒杀活动列表
     */
    @Override
    public List<SmsSeckillPromotionVo> queryList(SmsSeckillPromotionBo bo) {
        LambdaQueryWrapper<SmsSeckillPromotion> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SmsSeckillPromotion> buildQueryWrapper(SmsSeckillPromotionBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SmsSeckillPromotion> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(SmsSeckillPromotion::getId);
        lqw.eq(StringUtils.isNotBlank(bo.getTitle()), SmsSeckillPromotion::getTitle, bo.getTitle());
        lqw.eq(bo.getStartTime() != null, SmsSeckillPromotion::getStartTime, bo.getStartTime());
        lqw.eq(bo.getEndTime() != null, SmsSeckillPromotion::getEndTime, bo.getEndTime());
        lqw.eq(bo.getStatus() != null, SmsSeckillPromotion::getStatus, bo.getStatus());
        lqw.eq(bo.getUserId() != null, SmsSeckillPromotion::getUserId, bo.getUserId());
        return lqw;
    }

    /**
     * 新增秒杀活动
     *
     * @param bo 秒杀活动
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(SmsSeckillPromotionBo bo) {
        SmsSeckillPromotion add = MapstructUtils.convert(bo, SmsSeckillPromotion.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改秒杀活动
     *
     * @param bo 秒杀活动
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(SmsSeckillPromotionBo bo) {
        SmsSeckillPromotion update = MapstructUtils.convert(bo, SmsSeckillPromotion.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SmsSeckillPromotion entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除秒杀活动信息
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
