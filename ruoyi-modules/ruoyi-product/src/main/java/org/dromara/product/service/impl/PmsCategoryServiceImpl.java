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
import org.dromara.product.domain.bo.PmsCategoryBo;
import org.dromara.product.domain.vo.PmsCategoryVo;
import org.dromara.product.domain.PmsCategory;
import org.dromara.product.mapper.PmsCategoryMapper;
import org.dromara.product.service.IPmsCategoryService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 商品三级分类Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PmsCategoryServiceImpl implements IPmsCategoryService {

    private final PmsCategoryMapper baseMapper;

    /**
     * 查询商品三级分类
     *
     * @param catId 主键
     * @return 商品三级分类
     */
    @Override
    public PmsCategoryVo queryById(Long catId){
        return baseMapper.selectVoById(catId);
    }

    /**
     * 分页查询商品三级分类列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 商品三级分类分页列表
     */
    @Override
    public TableDataInfo<PmsCategoryVo> queryPageList(PmsCategoryBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PmsCategory> lqw = buildQueryWrapper(bo);
        Page<PmsCategoryVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的商品三级分类列表
     *
     * @param bo 查询条件
     * @return 商品三级分类列表
     */
    @Override
    public List<PmsCategoryVo> queryList(PmsCategoryBo bo) {
        LambdaQueryWrapper<PmsCategory> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PmsCategory> buildQueryWrapper(PmsCategoryBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PmsCategory> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PmsCategory::getCatId);
        lqw.like(StringUtils.isNotBlank(bo.getName()), PmsCategory::getName, bo.getName());
        lqw.eq(bo.getParentCid() != null, PmsCategory::getParentCid, bo.getParentCid());
        lqw.eq(bo.getCatLevel() != null, PmsCategory::getCatLevel, bo.getCatLevel());
        lqw.eq(bo.getShowStatus() != null, PmsCategory::getShowStatus, bo.getShowStatus());
        lqw.eq(bo.getSort() != null, PmsCategory::getSort, bo.getSort());
        lqw.eq(StringUtils.isNotBlank(bo.getIcon()), PmsCategory::getIcon, bo.getIcon());
        lqw.eq(StringUtils.isNotBlank(bo.getProductUnit()), PmsCategory::getProductUnit, bo.getProductUnit());
        lqw.eq(bo.getProductCount() != null, PmsCategory::getProductCount, bo.getProductCount());
        return lqw;
    }

    /**
     * 新增商品三级分类
     *
     * @param bo 商品三级分类
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PmsCategoryBo bo) {
        PmsCategory add = MapstructUtils.convert(bo, PmsCategory.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setCatId(add.getCatId());
        }
        return flag;
    }

    /**
     * 修改商品三级分类
     *
     * @param bo 商品三级分类
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PmsCategoryBo bo) {
        PmsCategory update = MapstructUtils.convert(bo, PmsCategory.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PmsCategory entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除商品三级分类信息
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
