package org.dromara.order.service.impl;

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
import org.dromara.order.domain.bo.OmsOrderOperateHistoryBo;
import org.dromara.order.domain.vo.OmsOrderOperateHistoryVo;
import org.dromara.order.domain.OmsOrderOperateHistory;
import org.dromara.order.mapper.OmsOrderOperateHistoryMapper;
import org.dromara.order.service.IOmsOrderOperateHistoryService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 订单操作历史记录Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class OmsOrderOperateHistoryServiceImpl implements IOmsOrderOperateHistoryService {

    private final OmsOrderOperateHistoryMapper baseMapper;

    /**
     * 查询订单操作历史记录
     *
     * @param id 主键
     * @return 订单操作历史记录
     */
    @Override
    public OmsOrderOperateHistoryVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询订单操作历史记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 订单操作历史记录分页列表
     */
    @Override
    public TableDataInfo<OmsOrderOperateHistoryVo> queryPageList(OmsOrderOperateHistoryBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<OmsOrderOperateHistory> lqw = buildQueryWrapper(bo);
        Page<OmsOrderOperateHistoryVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的订单操作历史记录列表
     *
     * @param bo 查询条件
     * @return 订单操作历史记录列表
     */
    @Override
    public List<OmsOrderOperateHistoryVo> queryList(OmsOrderOperateHistoryBo bo) {
        LambdaQueryWrapper<OmsOrderOperateHistory> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<OmsOrderOperateHistory> buildQueryWrapper(OmsOrderOperateHistoryBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<OmsOrderOperateHistory> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(OmsOrderOperateHistory::getId);
        lqw.eq(bo.getOrderId() != null, OmsOrderOperateHistory::getOrderId, bo.getOrderId());
        lqw.eq(StringUtils.isNotBlank(bo.getOperateMan()), OmsOrderOperateHistory::getOperateMan, bo.getOperateMan());
        lqw.eq(bo.getOrderStatus() != null, OmsOrderOperateHistory::getOrderStatus, bo.getOrderStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getNote()), OmsOrderOperateHistory::getNote, bo.getNote());
        return lqw;
    }

    /**
     * 新增订单操作历史记录
     *
     * @param bo 订单操作历史记录
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(OmsOrderOperateHistoryBo bo) {
        OmsOrderOperateHistory add = MapstructUtils.convert(bo, OmsOrderOperateHistory.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改订单操作历史记录
     *
     * @param bo 订单操作历史记录
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(OmsOrderOperateHistoryBo bo) {
        OmsOrderOperateHistory update = MapstructUtils.convert(bo, OmsOrderOperateHistory.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(OmsOrderOperateHistory entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除订单操作历史记录信息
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
