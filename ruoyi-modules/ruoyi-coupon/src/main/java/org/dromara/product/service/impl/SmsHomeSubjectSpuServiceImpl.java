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
import org.dromara.product.domain.bo.SmsHomeSubjectSpuBo;
import org.dromara.product.domain.vo.SmsHomeSubjectSpuVo;
import org.dromara.product.domain.SmsHomeSubjectSpu;
import org.dromara.product.mapper.SmsHomeSubjectSpuMapper;
import org.dromara.product.service.ISmsHomeSubjectSpuService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 专题商品Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class SmsHomeSubjectSpuServiceImpl implements ISmsHomeSubjectSpuService {

    private final SmsHomeSubjectSpuMapper baseMapper;

    /**
     * 查询专题商品
     *
     * @param id 主键
     * @return 专题商品
     */
    @Override
    public SmsHomeSubjectSpuVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询专题商品列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 专题商品分页列表
     */
    @Override
    public TableDataInfo<SmsHomeSubjectSpuVo> queryPageList(SmsHomeSubjectSpuBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SmsHomeSubjectSpu> lqw = buildQueryWrapper(bo);
        Page<SmsHomeSubjectSpuVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的专题商品列表
     *
     * @param bo 查询条件
     * @return 专题商品列表
     */
    @Override
    public List<SmsHomeSubjectSpuVo> queryList(SmsHomeSubjectSpuBo bo) {
        LambdaQueryWrapper<SmsHomeSubjectSpu> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SmsHomeSubjectSpu> buildQueryWrapper(SmsHomeSubjectSpuBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SmsHomeSubjectSpu> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(SmsHomeSubjectSpu::getId);
        lqw.like(StringUtils.isNotBlank(bo.getName()), SmsHomeSubjectSpu::getName, bo.getName());
        lqw.eq(bo.getSubjectId() != null, SmsHomeSubjectSpu::getSubjectId, bo.getSubjectId());
        lqw.eq(bo.getSpuId() != null, SmsHomeSubjectSpu::getSpuId, bo.getSpuId());
        lqw.eq(bo.getSort() != null, SmsHomeSubjectSpu::getSort, bo.getSort());
        return lqw;
    }

    /**
     * 新增专题商品
     *
     * @param bo 专题商品
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(SmsHomeSubjectSpuBo bo) {
        SmsHomeSubjectSpu add = MapstructUtils.convert(bo, SmsHomeSubjectSpu.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改专题商品
     *
     * @param bo 专题商品
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(SmsHomeSubjectSpuBo bo) {
        SmsHomeSubjectSpu update = MapstructUtils.convert(bo, SmsHomeSubjectSpu.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SmsHomeSubjectSpu entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除专题商品信息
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
