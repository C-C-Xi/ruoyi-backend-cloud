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
import org.dromara.product.domain.bo.PmsProductAttrValueBo;
import org.dromara.product.domain.vo.PmsProductAttrValueVo;
import org.dromara.product.domain.PmsProductAttrValue;
import org.dromara.product.mapper.PmsProductAttrValueMapper;
import org.dromara.product.service.IPmsProductAttrValueService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * spu属性值Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class PmsProductAttrValueServiceImpl implements IPmsProductAttrValueService {

    private final PmsProductAttrValueMapper baseMapper;

    /**
     * 查询spu属性值
     *
     * @param id 主键
     * @return spu属性值
     */
    @Override
    public PmsProductAttrValueVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询spu属性值列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return spu属性值分页列表
     */
    @Override
    public TableDataInfo<PmsProductAttrValueVo> queryPageList(PmsProductAttrValueBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<PmsProductAttrValue> lqw = buildQueryWrapper(bo);
        Page<PmsProductAttrValueVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的spu属性值列表
     *
     * @param bo 查询条件
     * @return spu属性值列表
     */
    @Override
    public List<PmsProductAttrValueVo> queryList(PmsProductAttrValueBo bo) {
        LambdaQueryWrapper<PmsProductAttrValue> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<PmsProductAttrValue> buildQueryWrapper(PmsProductAttrValueBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<PmsProductAttrValue> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(PmsProductAttrValue::getId);
        lqw.eq(bo.getSpuId() != null, PmsProductAttrValue::getSpuId, bo.getSpuId());
        lqw.eq(bo.getAttrId() != null, PmsProductAttrValue::getAttrId, bo.getAttrId());
        lqw.like(StringUtils.isNotBlank(bo.getAttrName()), PmsProductAttrValue::getAttrName, bo.getAttrName());
        lqw.eq(StringUtils.isNotBlank(bo.getAttrValue()), PmsProductAttrValue::getAttrValue, bo.getAttrValue());
        lqw.eq(bo.getAttrSort() != null, PmsProductAttrValue::getAttrSort, bo.getAttrSort());
        lqw.eq(bo.getQuickShow() != null, PmsProductAttrValue::getQuickShow, bo.getQuickShow());
        return lqw;
    }

    /**
     * 新增spu属性值
     *
     * @param bo spu属性值
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(PmsProductAttrValueBo bo) {
        PmsProductAttrValue add = MapstructUtils.convert(bo, PmsProductAttrValue.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改spu属性值
     *
     * @param bo spu属性值
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(PmsProductAttrValueBo bo) {
        PmsProductAttrValue update = MapstructUtils.convert(bo, PmsProductAttrValue.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(PmsProductAttrValue entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除spu属性值信息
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
