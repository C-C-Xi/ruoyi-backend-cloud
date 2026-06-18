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
import org.dromara.product.domain.bo.PmsCategoryBrandRelationBo;
import org.dromara.product.domain.vo.PmsCategoryBrandRelationVo;
import org.dromara.product.domain.PmsCategoryBrandRelation;
import org.dromara.product.mapper.PmsCategoryBrandRelationMapper;
import org.dromara.product.service.IPmsCategoryBrandRelationService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 品牌分类关联Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PmsCategoryBrandRelationServiceImpl implements IPmsCategoryBrandRelationService {

    private final PmsCategoryBrandRelationMapper baseMapper;

    /**
     * 查询品牌分类关联
     *
     * @param id 主键
     * @return 品牌分类关联
     */
    @Override
    public PmsCategoryBrandRelationVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询品牌分类关联列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 品牌分类关联分页列表
     */
    @Override
    public TableDataInfo<PmsCategoryBrandRelationVo> queryPageList(PmsCategoryBrandRelationBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PmsCategoryBrandRelation> lqw = buildQueryWrapper(bo);
        Page<PmsCategoryBrandRelationVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的品牌分类关联列表
     *
     * @param bo 查询条件
     * @return 品牌分类关联列表
     */
    @Override
    public List<PmsCategoryBrandRelationVo> queryList(PmsCategoryBrandRelationBo bo) {
        LambdaQueryWrapper<PmsCategoryBrandRelation> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PmsCategoryBrandRelation> buildQueryWrapper(PmsCategoryBrandRelationBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PmsCategoryBrandRelation> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PmsCategoryBrandRelation::getId);
        lqw.eq(bo.getBrandId() != null, PmsCategoryBrandRelation::getBrandId, bo.getBrandId());
        lqw.eq(bo.getCatelogId() != null, PmsCategoryBrandRelation::getCatelogId, bo.getCatelogId());
        lqw.like(StringUtils.isNotBlank(bo.getBrandName()), PmsCategoryBrandRelation::getBrandName, bo.getBrandName());
        lqw.like(StringUtils.isNotBlank(bo.getCatelogName()), PmsCategoryBrandRelation::getCatelogName, bo.getCatelogName());
        return lqw;
    }

    /**
     * 新增品牌分类关联
     *
     * @param bo 品牌分类关联
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PmsCategoryBrandRelationBo bo) {
        PmsCategoryBrandRelation add = MapstructUtils.convert(bo, PmsCategoryBrandRelation.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改品牌分类关联
     *
     * @param bo 品牌分类关联
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PmsCategoryBrandRelationBo bo) {
        PmsCategoryBrandRelation update = MapstructUtils.convert(bo, PmsCategoryBrandRelation.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PmsCategoryBrandRelation entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除品牌分类关联信息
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
