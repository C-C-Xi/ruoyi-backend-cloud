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
import org.dromara.product.domain.bo.PmsAttrAttrgroupRelationBo;
import org.dromara.product.domain.vo.PmsAttrAttrgroupRelationVo;
import org.dromara.product.domain.PmsAttrAttrgroupRelation;
import org.dromara.product.mapper.PmsAttrAttrgroupRelationMapper;
import org.dromara.product.service.IPmsAttrAttrgroupRelationService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 属性&属性分组关联Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PmsAttrAttrgroupRelationServiceImpl implements IPmsAttrAttrgroupRelationService {

    private final PmsAttrAttrgroupRelationMapper baseMapper;

    /**
     * 查询属性&属性分组关联
     *
     * @param id 主键
     * @return 属性&属性分组关联
     */
    @Override
    public PmsAttrAttrgroupRelationVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询属性&属性分组关联列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 属性&属性分组关联分页列表
     */
    @Override
    public TableDataInfo<PmsAttrAttrgroupRelationVo> queryPageList(PmsAttrAttrgroupRelationBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PmsAttrAttrgroupRelation> lqw = buildQueryWrapper(bo);
        Page<PmsAttrAttrgroupRelationVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的属性&属性分组关联列表
     *
     * @param bo 查询条件
     * @return 属性&属性分组关联列表
     */
    @Override
    public List<PmsAttrAttrgroupRelationVo> queryList(PmsAttrAttrgroupRelationBo bo) {
        LambdaQueryWrapper<PmsAttrAttrgroupRelation> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PmsAttrAttrgroupRelation> buildQueryWrapper(PmsAttrAttrgroupRelationBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PmsAttrAttrgroupRelation> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PmsAttrAttrgroupRelation::getId);
        lqw.eq(bo.getAttrId() != null, PmsAttrAttrgroupRelation::getAttrId, bo.getAttrId());
        lqw.eq(bo.getAttrGroupId() != null, PmsAttrAttrgroupRelation::getAttrGroupId, bo.getAttrGroupId());
        lqw.eq(bo.getAttrSort() != null, PmsAttrAttrgroupRelation::getAttrSort, bo.getAttrSort());
        return lqw;
    }

    /**
     * 新增属性&属性分组关联
     *
     * @param bo 属性&属性分组关联
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PmsAttrAttrgroupRelationBo bo) {
        PmsAttrAttrgroupRelation add = MapstructUtils.convert(bo, PmsAttrAttrgroupRelation.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改属性&属性分组关联
     *
     * @param bo 属性&属性分组关联
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PmsAttrAttrgroupRelationBo bo) {
        PmsAttrAttrgroupRelation update = MapstructUtils.convert(bo, PmsAttrAttrgroupRelation.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PmsAttrAttrgroupRelation entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除属性&属性分组关联信息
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
