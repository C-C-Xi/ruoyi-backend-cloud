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
import org.dromara.product.domain.bo.PmsSpuInfoDescBo;
import org.dromara.product.domain.vo.PmsSpuInfoDescVo;
import org.dromara.product.domain.PmsSpuInfoDesc;
import org.dromara.product.mapper.PmsSpuInfoDescMapper;
import org.dromara.product.service.IPmsSpuInfoDescService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * spu信息介绍Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PmsSpuInfoDescServiceImpl implements IPmsSpuInfoDescService {

    private final PmsSpuInfoDescMapper baseMapper;

    /**
     * 查询spu信息介绍
     *
     * @param spuId 主键
     * @return spu信息介绍
     */
    @Override
    public PmsSpuInfoDescVo queryById(Long spuId){
        return baseMapper.selectVoById(spuId);
    }

    /**
     * 分页查询spu信息介绍列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return spu信息介绍分页列表
     */
    @Override
    public TableDataInfo<PmsSpuInfoDescVo> queryPageList(PmsSpuInfoDescBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PmsSpuInfoDesc> lqw = buildQueryWrapper(bo);
        Page<PmsSpuInfoDescVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的spu信息介绍列表
     *
     * @param bo 查询条件
     * @return spu信息介绍列表
     */
    @Override
    public List<PmsSpuInfoDescVo> queryList(PmsSpuInfoDescBo bo) {
        LambdaQueryWrapper<PmsSpuInfoDesc> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PmsSpuInfoDesc> buildQueryWrapper(PmsSpuInfoDescBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PmsSpuInfoDesc> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PmsSpuInfoDesc::getSpuId);
        lqw.eq(StringUtils.isNotBlank(bo.getDecript()), PmsSpuInfoDesc::getDecript, bo.getDecript());
        return lqw;
    }

    /**
     * 新增spu信息介绍
     *
     * @param bo spu信息介绍
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PmsSpuInfoDescBo bo) {
        PmsSpuInfoDesc add = MapstructUtils.convert(bo, PmsSpuInfoDesc.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setSpuId(add.getSpuId());
        }
        return flag;
    }

    /**
     * 修改spu信息介绍
     *
     * @param bo spu信息介绍
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PmsSpuInfoDescBo bo) {
        PmsSpuInfoDesc update = MapstructUtils.convert(bo, PmsSpuInfoDesc.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PmsSpuInfoDesc entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除spu信息介绍信息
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
