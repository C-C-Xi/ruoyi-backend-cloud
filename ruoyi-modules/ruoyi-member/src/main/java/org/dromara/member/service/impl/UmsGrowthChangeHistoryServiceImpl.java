package org.dromara.member.service.impl;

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
import org.dromara.member.domain.bo.UmsGrowthChangeHistoryBo;
import org.dromara.member.domain.vo.UmsGrowthChangeHistoryVo;
import org.dromara.member.domain.UmsGrowthChangeHistory;
import org.dromara.member.mapper.UmsGrowthChangeHistoryMapper;
import org.dromara.member.service.IUmsGrowthChangeHistoryService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 成长值变化历史记录Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class UmsGrowthChangeHistoryServiceImpl implements IUmsGrowthChangeHistoryService {

    private final UmsGrowthChangeHistoryMapper baseMapper;

    /**
     * 查询成长值变化历史记录
     *
     * @param id 主键
     * @return 成长值变化历史记录
     */
    @Override
    public UmsGrowthChangeHistoryVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询成长值变化历史记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 成长值变化历史记录分页列表
     */
    @Override
    public TableDataInfo<UmsGrowthChangeHistoryVo> queryPageList(UmsGrowthChangeHistoryBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<UmsGrowthChangeHistory> lqw = buildQueryWrapper(bo);
        Page<UmsGrowthChangeHistoryVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的成长值变化历史记录列表
     *
     * @param bo 查询条件
     * @return 成长值变化历史记录列表
     */
    @Override
    public List<UmsGrowthChangeHistoryVo> queryList(UmsGrowthChangeHistoryBo bo) {
        LambdaQueryWrapper<UmsGrowthChangeHistory> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<UmsGrowthChangeHistory> buildQueryWrapper(UmsGrowthChangeHistoryBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<UmsGrowthChangeHistory> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(UmsGrowthChangeHistory::getId);
        lqw.eq(bo.getMemberId() != null, UmsGrowthChangeHistory::getMemberId, bo.getMemberId());
        lqw.eq(bo.getChangeCount() != null, UmsGrowthChangeHistory::getChangeCount, bo.getChangeCount());
        lqw.eq(StringUtils.isNotBlank(bo.getNote()), UmsGrowthChangeHistory::getNote, bo.getNote());
        lqw.eq(bo.getSourceType() != null, UmsGrowthChangeHistory::getSourceType, bo.getSourceType());
        return lqw;
    }

    /**
     * 新增成长值变化历史记录
     *
     * @param bo 成长值变化历史记录
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(UmsGrowthChangeHistoryBo bo) {
        UmsGrowthChangeHistory add = MapstructUtils.convert(bo, UmsGrowthChangeHistory.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改成长值变化历史记录
     *
     * @param bo 成长值变化历史记录
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(UmsGrowthChangeHistoryBo bo) {
        UmsGrowthChangeHistory update = MapstructUtils.convert(bo, UmsGrowthChangeHistory.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(UmsGrowthChangeHistory entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除成长值变化历史记录信息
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
