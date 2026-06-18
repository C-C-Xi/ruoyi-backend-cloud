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
import org.dromara.product.domain.bo.PmsSpuImagesBo;
import org.dromara.product.domain.vo.PmsSpuImagesVo;
import org.dromara.product.domain.PmsSpuImages;
import org.dromara.product.mapper.PmsSpuImagesMapper;
import org.dromara.product.service.IPmsSpuImagesService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * spu图片Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PmsSpuImagesServiceImpl implements IPmsSpuImagesService {

    private final PmsSpuImagesMapper baseMapper;

    /**
     * 查询spu图片
     *
     * @param id 主键
     * @return spu图片
     */
    @Override
    public PmsSpuImagesVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询spu图片列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return spu图片分页列表
     */
    @Override
    public TableDataInfo<PmsSpuImagesVo> queryPageList(PmsSpuImagesBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PmsSpuImages> lqw = buildQueryWrapper(bo);
        Page<PmsSpuImagesVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的spu图片列表
     *
     * @param bo 查询条件
     * @return spu图片列表
     */
    @Override
    public List<PmsSpuImagesVo> queryList(PmsSpuImagesBo bo) {
        LambdaQueryWrapper<PmsSpuImages> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PmsSpuImages> buildQueryWrapper(PmsSpuImagesBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PmsSpuImages> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PmsSpuImages::getId);
        lqw.eq(bo.getSpuId() != null, PmsSpuImages::getSpuId, bo.getSpuId());
        lqw.like(StringUtils.isNotBlank(bo.getImgName()), PmsSpuImages::getImgName, bo.getImgName());
        lqw.eq(StringUtils.isNotBlank(bo.getImgUrl()), PmsSpuImages::getImgUrl, bo.getImgUrl());
        lqw.eq(bo.getImgSort() != null, PmsSpuImages::getImgSort, bo.getImgSort());
        lqw.eq(bo.getDefaultImg() != null, PmsSpuImages::getDefaultImg, bo.getDefaultImg());
        return lqw;
    }

    /**
     * 新增spu图片
     *
     * @param bo spu图片
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PmsSpuImagesBo bo) {
        PmsSpuImages add = MapstructUtils.convert(bo, PmsSpuImages.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改spu图片
     *
     * @param bo spu图片
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PmsSpuImagesBo bo) {
        PmsSpuImages update = MapstructUtils.convert(bo, PmsSpuImages.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PmsSpuImages entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除spu图片信息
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
