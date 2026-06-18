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
import org.dromara.product.domain.bo.PmsSpuInfoBo;
import org.dromara.product.domain.vo.PmsSpuInfoVo;
import org.dromara.product.domain.PmsSpuInfo;
import org.dromara.product.mapper.PmsSpuInfoMapper;
import org.dromara.product.service.IPmsSpuInfoService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * spu信息Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PmsSpuInfoServiceImpl implements IPmsSpuInfoService {

    private final PmsSpuInfoMapper baseMapper;

    /**
     * 查询spu信息
     *
     * @param id 主键
     * @return spu信息
     */
    @Override
    public PmsSpuInfoVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询spu信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return spu信息分页列表
     */
    @Override
    public TableDataInfo<PmsSpuInfoVo> queryPageList(PmsSpuInfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PmsSpuInfo> lqw = buildQueryWrapper(bo);
        Page<PmsSpuInfoVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的spu信息列表
     *
     * @param bo 查询条件
     * @return spu信息列表
     */
    @Override
    public List<PmsSpuInfoVo> queryList(PmsSpuInfoBo bo) {
        LambdaQueryWrapper<PmsSpuInfo> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PmsSpuInfo> buildQueryWrapper(PmsSpuInfoBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PmsSpuInfo> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PmsSpuInfo::getId);
        lqw.like(StringUtils.isNotBlank(bo.getSpuName()), PmsSpuInfo::getSpuName, bo.getSpuName());
        lqw.eq(StringUtils.isNotBlank(bo.getSpuDescription()), PmsSpuInfo::getSpuDescription, bo.getSpuDescription());
        lqw.eq(bo.getCatalogId() != null, PmsSpuInfo::getCatalogId, bo.getCatalogId());
        lqw.eq(bo.getBrandId() != null, PmsSpuInfo::getBrandId, bo.getBrandId());
        lqw.eq(bo.getWeight() != null, PmsSpuInfo::getWeight, bo.getWeight());
        lqw.eq(bo.getPublishStatus() != null, PmsSpuInfo::getPublishStatus, bo.getPublishStatus());
        return lqw;
    }

    /**
     * 新增spu信息
     *
     * @param bo spu信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PmsSpuInfoBo bo) {
        PmsSpuInfo add = MapstructUtils.convert(bo, PmsSpuInfo.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改spu信息
     *
     * @param bo spu信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PmsSpuInfoBo bo) {
        PmsSpuInfo update = MapstructUtils.convert(bo, PmsSpuInfo.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PmsSpuInfo entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除spu信息信息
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
