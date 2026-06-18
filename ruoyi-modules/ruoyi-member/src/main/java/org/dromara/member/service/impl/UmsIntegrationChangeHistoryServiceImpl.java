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
import org.dromara.member.domain.bo.UmsIntegrationChangeHistoryBo;
import org.dromara.member.domain.vo.UmsIntegrationChangeHistoryVo;
import org.dromara.member.domain.UmsIntegrationChangeHistory;
import org.dromara.member.mapper.UmsIntegrationChangeHistoryMapper;
import org.dromara.member.service.IUmsIntegrationChangeHistoryService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 积分变化历史记录Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class UmsIntegrationChangeHistoryServiceImpl implements IUmsIntegrationChangeHistoryService {

    private final UmsIntegrationChangeHistoryMapper baseMapper;

    /**
     * 查询积分变化历史记录
     *
     * @param id 主键
     * @return 积分变化历史记录
     */
    @Override
    public UmsIntegrationChangeHistoryVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询积分变化历史记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 积分变化历史记录分页列表
     */
    @Override
    public TableDataInfo<UmsIntegrationChangeHistoryVo> queryPageList(UmsIntegrationChangeHistoryBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<UmsIntegrationChangeHistory> lqw = buildQueryWrapper(bo);
        Page<UmsIntegrationChangeHistoryVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的积分变化历史记录列表
     *
     * @param bo 查询条件
     * @return 积分变化历史记录列表
     */
    @Override
    public List<UmsIntegrationChangeHistoryVo> queryList(UmsIntegrationChangeHistoryBo bo) {
        LambdaQueryWrapper<UmsIntegrationChangeHistory> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<UmsIntegrationChangeHistory> buildQueryWrapper(UmsIntegrationChangeHistoryBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<UmsIntegrationChangeHistory> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(UmsIntegrationChangeHistory::getId);
        lqw.eq(bo.getMemberId() != null, UmsIntegrationChangeHistory::getMemberId, bo.getMemberId());
        lqw.eq(bo.getChangeCount() != null, UmsIntegrationChangeHistory::getChangeCount, bo.getChangeCount());
        lqw.eq(StringUtils.isNotBlank(bo.getNote()), UmsIntegrationChangeHistory::getNote, bo.getNote());
        lqw.eq(bo.getSourceTyoe() != null, UmsIntegrationChangeHistory::getSourceTyoe, bo.getSourceTyoe());
        return lqw;
    }

    /**
     * 新增积分变化历史记录
     *
     * @param bo 积分变化历史记录
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(UmsIntegrationChangeHistoryBo bo) {
        UmsIntegrationChangeHistory add = MapstructUtils.convert(bo, UmsIntegrationChangeHistory.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改积分变化历史记录
     *
     * @param bo 积分变化历史记录
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(UmsIntegrationChangeHistoryBo bo) {
        UmsIntegrationChangeHistory update = MapstructUtils.convert(bo, UmsIntegrationChangeHistory.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(UmsIntegrationChangeHistory entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除积分变化历史记录信息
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
