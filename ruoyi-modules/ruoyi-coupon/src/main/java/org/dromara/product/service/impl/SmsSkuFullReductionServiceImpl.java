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
import org.dromara.product.domain.bo.SmsSkuFullReductionBo;
import org.dromara.product.domain.vo.SmsSkuFullReductionVo;
import org.dromara.product.domain.SmsSkuFullReduction;
import org.dromara.product.mapper.SmsSkuFullReductionMapper;
import org.dromara.product.service.ISmsSkuFullReductionService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 商品满减信息Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class SmsSkuFullReductionServiceImpl implements ISmsSkuFullReductionService {

    private final SmsSkuFullReductionMapper baseMapper;

    /**
     * 查询商品满减信息
     *
     * @param id 主键
     * @return 商品满减信息
     */
    @Override
    public SmsSkuFullReductionVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询商品满减信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 商品满减信息分页列表
     */
    @Override
    public TableDataInfo<SmsSkuFullReductionVo> queryPageList(SmsSkuFullReductionBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SmsSkuFullReduction> lqw = buildQueryWrapper(bo);
        Page<SmsSkuFullReductionVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的商品满减信息列表
     *
     * @param bo 查询条件
     * @return 商品满减信息列表
     */
    @Override
    public List<SmsSkuFullReductionVo> queryList(SmsSkuFullReductionBo bo) {
        LambdaQueryWrapper<SmsSkuFullReduction> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SmsSkuFullReduction> buildQueryWrapper(SmsSkuFullReductionBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SmsSkuFullReduction> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(SmsSkuFullReduction::getId);
        lqw.eq(bo.getSkuId() != null, SmsSkuFullReduction::getSkuId, bo.getSkuId());
        lqw.eq(bo.getFullPrice() != null, SmsSkuFullReduction::getFullPrice, bo.getFullPrice());
        lqw.eq(bo.getReducePrice() != null, SmsSkuFullReduction::getReducePrice, bo.getReducePrice());
        lqw.eq(bo.getAddOther() != null, SmsSkuFullReduction::getAddOther, bo.getAddOther());
        return lqw;
    }

    /**
     * 新增商品满减信息
     *
     * @param bo 商品满减信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(SmsSkuFullReductionBo bo) {
        SmsSkuFullReduction add = MapstructUtils.convert(bo, SmsSkuFullReduction.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改商品满减信息
     *
     * @param bo 商品满减信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(SmsSkuFullReductionBo bo) {
        SmsSkuFullReduction update = MapstructUtils.convert(bo, SmsSkuFullReduction.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SmsSkuFullReduction entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除商品满减信息信息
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
