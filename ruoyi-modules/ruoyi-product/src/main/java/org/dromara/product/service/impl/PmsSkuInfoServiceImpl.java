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
import org.dromara.product.domain.bo.PmsSkuInfoBo;
import org.dromara.product.domain.vo.PmsSkuInfoVo;
import org.dromara.product.domain.PmsSkuInfo;
import org.dromara.product.mapper.PmsSkuInfoMapper;
import org.dromara.product.service.IPmsSkuInfoService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * sku信息Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PmsSkuInfoServiceImpl implements IPmsSkuInfoService {

    private final PmsSkuInfoMapper baseMapper;

    /**
     * 查询sku信息
     *
     * @param skuId 主键
     * @return sku信息
     */
    @Override
    public PmsSkuInfoVo queryById(Long skuId){
        return baseMapper.selectVoById(skuId);
    }

    /**
     * 分页查询sku信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return sku信息分页列表
     */
    @Override
    public TableDataInfo<PmsSkuInfoVo> queryPageList(PmsSkuInfoBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PmsSkuInfo> lqw = buildQueryWrapper(bo);
        Page<PmsSkuInfoVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的sku信息列表
     *
     * @param bo 查询条件
     * @return sku信息列表
     */
    @Override
    public List<PmsSkuInfoVo> queryList(PmsSkuInfoBo bo) {
        LambdaQueryWrapper<PmsSkuInfo> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PmsSkuInfo> buildQueryWrapper(PmsSkuInfoBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PmsSkuInfo> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PmsSkuInfo::getSkuId);
        lqw.eq(bo.getSpuId() != null, PmsSkuInfo::getSpuId, bo.getSpuId());
        lqw.like(StringUtils.isNotBlank(bo.getSkuName()), PmsSkuInfo::getSkuName, bo.getSkuName());
        lqw.eq(StringUtils.isNotBlank(bo.getSkuDesc()), PmsSkuInfo::getSkuDesc, bo.getSkuDesc());
        lqw.eq(bo.getCatalogId() != null, PmsSkuInfo::getCatalogId, bo.getCatalogId());
        lqw.eq(bo.getBrandId() != null, PmsSkuInfo::getBrandId, bo.getBrandId());
        lqw.eq(StringUtils.isNotBlank(bo.getSkuDefaultImg()), PmsSkuInfo::getSkuDefaultImg, bo.getSkuDefaultImg());
        lqw.eq(StringUtils.isNotBlank(bo.getSkuTitle()), PmsSkuInfo::getSkuTitle, bo.getSkuTitle());
        lqw.eq(StringUtils.isNotBlank(bo.getSkuSubtitle()), PmsSkuInfo::getSkuSubtitle, bo.getSkuSubtitle());
        lqw.eq(bo.getPrice() != null, PmsSkuInfo::getPrice, bo.getPrice());
        lqw.eq(bo.getSaleCount() != null, PmsSkuInfo::getSaleCount, bo.getSaleCount());
        return lqw;
    }

    /**
     * 新增sku信息
     *
     * @param bo sku信息
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PmsSkuInfoBo bo) {
        PmsSkuInfo add = MapstructUtils.convert(bo, PmsSkuInfo.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setSkuId(add.getSkuId());
        }
        return flag;
    }

    /**
     * 修改sku信息
     *
     * @param bo sku信息
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PmsSkuInfoBo bo) {
        PmsSkuInfo update = MapstructUtils.convert(bo, PmsSkuInfo.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PmsSkuInfo entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除sku信息信息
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
