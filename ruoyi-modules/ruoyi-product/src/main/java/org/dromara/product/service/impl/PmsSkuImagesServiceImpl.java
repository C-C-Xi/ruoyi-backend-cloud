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
import org.dromara.product.domain.bo.PmsSkuImagesBo;
import org.dromara.product.domain.vo.PmsSkuImagesVo;
import org.dromara.product.domain.PmsSkuImages;
import org.dromara.product.mapper.PmsSkuImagesMapper;
import org.dromara.product.service.IPmsSkuImagesService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * sku图片Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PmsSkuImagesServiceImpl implements IPmsSkuImagesService {

    private final PmsSkuImagesMapper baseMapper;

    /**
     * 查询sku图片
     *
     * @param id 主键
     * @return sku图片
     */
    @Override
    public PmsSkuImagesVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询sku图片列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return sku图片分页列表
     */
    @Override
    public TableDataInfo<PmsSkuImagesVo> queryPageList(PmsSkuImagesBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PmsSkuImages> lqw = buildQueryWrapper(bo);
        Page<PmsSkuImagesVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的sku图片列表
     *
     * @param bo 查询条件
     * @return sku图片列表
     */
    @Override
    public List<PmsSkuImagesVo> queryList(PmsSkuImagesBo bo) {
        LambdaQueryWrapper<PmsSkuImages> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PmsSkuImages> buildQueryWrapper(PmsSkuImagesBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PmsSkuImages> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PmsSkuImages::getId);
        lqw.eq(bo.getSkuId() != null, PmsSkuImages::getSkuId, bo.getSkuId());
        lqw.eq(StringUtils.isNotBlank(bo.getImgUrl()), PmsSkuImages::getImgUrl, bo.getImgUrl());
        lqw.eq(bo.getImgSort() != null, PmsSkuImages::getImgSort, bo.getImgSort());
        lqw.eq(bo.getDefaultImg() != null, PmsSkuImages::getDefaultImg, bo.getDefaultImg());
        return lqw;
    }

    /**
     * 新增sku图片
     *
     * @param bo sku图片
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PmsSkuImagesBo bo) {
        PmsSkuImages add = MapstructUtils.convert(bo, PmsSkuImages.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改sku图片
     *
     * @param bo sku图片
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PmsSkuImagesBo bo) {
        PmsSkuImages update = MapstructUtils.convert(bo, PmsSkuImages.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PmsSkuImages entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除sku图片信息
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
