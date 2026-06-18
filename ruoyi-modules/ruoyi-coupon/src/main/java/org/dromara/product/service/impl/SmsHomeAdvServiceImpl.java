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
import org.dromara.product.domain.bo.SmsHomeAdvBo;
import org.dromara.product.domain.vo.SmsHomeAdvVo;
import org.dromara.product.domain.SmsHomeAdv;
import org.dromara.product.mapper.SmsHomeAdvMapper;
import org.dromara.product.service.ISmsHomeAdvService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 首页轮播广告Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-05
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class SmsHomeAdvServiceImpl implements ISmsHomeAdvService {

    private final SmsHomeAdvMapper baseMapper;

    /**
     * 查询首页轮播广告
     *
     * @param id 主键
     * @return 首页轮播广告
     */
    @Override
    public SmsHomeAdvVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询首页轮播广告列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 首页轮播广告分页列表
     */
    @Override
    public TableDataInfo<SmsHomeAdvVo> queryPageList(SmsHomeAdvBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<SmsHomeAdv> lqw = buildQueryWrapper(bo);
        Page<SmsHomeAdvVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的首页轮播广告列表
     *
     * @param bo 查询条件
     * @return 首页轮播广告列表
     */
    @Override
    public List<SmsHomeAdvVo> queryList(SmsHomeAdvBo bo) {
        LambdaQueryWrapper<SmsHomeAdv> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<SmsHomeAdv> buildQueryWrapper(SmsHomeAdvBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<SmsHomeAdv> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(SmsHomeAdv::getId);
        lqw.like(StringUtils.isNotBlank(bo.getName()), SmsHomeAdv::getName, bo.getName());
        lqw.eq(StringUtils.isNotBlank(bo.getPic()), SmsHomeAdv::getPic, bo.getPic());
        lqw.eq(bo.getStartTime() != null, SmsHomeAdv::getStartTime, bo.getStartTime());
        lqw.eq(bo.getEndTime() != null, SmsHomeAdv::getEndTime, bo.getEndTime());
        lqw.eq(bo.getStatus() != null, SmsHomeAdv::getStatus, bo.getStatus());
        lqw.eq(bo.getClickCount() != null, SmsHomeAdv::getClickCount, bo.getClickCount());
        lqw.eq(StringUtils.isNotBlank(bo.getUrl()), SmsHomeAdv::getUrl, bo.getUrl());
        lqw.eq(StringUtils.isNotBlank(bo.getNote()), SmsHomeAdv::getNote, bo.getNote());
        lqw.eq(bo.getSort() != null, SmsHomeAdv::getSort, bo.getSort());
        lqw.eq(bo.getPublisherId() != null, SmsHomeAdv::getPublisherId, bo.getPublisherId());
        lqw.eq(bo.getAuthId() != null, SmsHomeAdv::getAuthId, bo.getAuthId());
        return lqw;
    }

    /**
     * 新增首页轮播广告
     *
     * @param bo 首页轮播广告
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(SmsHomeAdvBo bo) {
        SmsHomeAdv add = MapstructUtils.convert(bo, SmsHomeAdv.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改首页轮播广告
     *
     * @param bo 首页轮播广告
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(SmsHomeAdvBo bo) {
        SmsHomeAdv update = MapstructUtils.convert(bo, SmsHomeAdv.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(SmsHomeAdv entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除首页轮播广告信息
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
