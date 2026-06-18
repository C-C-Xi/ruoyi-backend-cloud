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
import org.dromara.product.domain.bo.SmsSpuBoundsBo;
import org.dromara.product.domain.vo.SmsSpuBoundsVo;
import org.dromara.product.domain.SmsSpuBounds;
import org.dromara.product.mapper.SmsSpuBoundsMapper;
import org.dromara.product.service.ISmsSpuBoundsService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 商品spu积分设置Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class SmsSpuBoundsServiceImpl implements ISmsSpuBoundsService {

    private final SmsSpuBoundsMapper baseMapper;

    /**
     * 查询商品spu积分设置
     *
     * @param id 主键
     * @return 商品spu积分设置
     */
    @Override
    public SmsSpuBoundsVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询商品spu积分设置列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 商品spu积分设置分页列表
     */
    @Override
    public TableDataInfo<SmsSpuBoundsVo> queryPageList(SmsSpuBoundsBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SmsSpuBounds> lqw = buildQueryWrapper(bo);
        Page<SmsSpuBoundsVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的商品spu积分设置列表
     *
     * @param bo 查询条件
     * @return 商品spu积分设置列表
     */
    @Override
    public List<SmsSpuBoundsVo> queryList(SmsSpuBoundsBo bo) {
        LambdaQueryWrapper<SmsSpuBounds> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SmsSpuBounds> buildQueryWrapper(SmsSpuBoundsBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SmsSpuBounds> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(SmsSpuBounds::getId);
        lqw.eq(bo.getSpuId() != null, SmsSpuBounds::getSpuId, bo.getSpuId());
        lqw.eq(bo.getGrowBounds() != null, SmsSpuBounds::getGrowBounds, bo.getGrowBounds());
        lqw.eq(bo.getBuyBounds() != null, SmsSpuBounds::getBuyBounds, bo.getBuyBounds());
        lqw.eq(bo.getWork() != null, SmsSpuBounds::getWork, bo.getWork());
        return lqw;
    }

    /**
     * 新增商品spu积分设置
     *
     * @param bo 商品spu积分设置
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(SmsSpuBoundsBo bo) {
        SmsSpuBounds add = MapstructUtils.convert(bo, SmsSpuBounds.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改商品spu积分设置
     *
     * @param bo 商品spu积分设置
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(SmsSpuBoundsBo bo) {
        SmsSpuBounds update = MapstructUtils.convert(bo, SmsSpuBounds.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SmsSpuBounds entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除商品spu积分设置信息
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
