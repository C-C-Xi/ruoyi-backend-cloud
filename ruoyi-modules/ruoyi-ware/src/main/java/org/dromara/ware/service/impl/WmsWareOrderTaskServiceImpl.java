package org.dromara.ware.service.impl;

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
import org.dromara.ware.domain.bo.WmsWareOrderTaskBo;
import org.dromara.ware.domain.vo.WmsWareOrderTaskVo;
import org.dromara.ware.domain.WmsWareOrderTask;
import org.dromara.ware.mapper.WmsWareOrderTaskMapper;
import org.dromara.ware.service.IWmsWareOrderTaskService;

import java.util.List;
import java.util.Map;
import java.util.Collection;

/**
 * 库存工作单Service业务层处理
 *
 * @author LionLi
 * @date 2026-06-04
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class WmsWareOrderTaskServiceImpl implements IWmsWareOrderTaskService {

    private final WmsWareOrderTaskMapper baseMapper;

    /**
     * 查询库存工作单
     *
     * @param id 主键
     * @return 库存工作单
     */
    @Override
    public WmsWareOrderTaskVo queryById(Long id){
        return baseMapper.selectVoById(id);
    }

    /**
     * 分页查询库存工作单列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 库存工作单分页列表
     */
    @Override
    public TableDataInfo<WmsWareOrderTaskVo> queryPageList(WmsWareOrderTaskBo bo, PageQuery pageQuery) {
        LambdaQueryWrapper<WmsWareOrderTask> lqw = buildQueryWrapper(bo);
        Page<WmsWareOrderTaskVo> result = baseMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(result);
    }

    /**
     * 查询符合条件的库存工作单列表
     *
     * @param bo 查询条件
     * @return 库存工作单列表
     */
    @Override
    public List<WmsWareOrderTaskVo> queryList(WmsWareOrderTaskBo bo) {
        LambdaQueryWrapper<WmsWareOrderTask> lqw = buildQueryWrapper(bo);
        return baseMapper.selectVoList(lqw);
    }

    private LambdaQueryWrapper<WmsWareOrderTask> buildQueryWrapper(WmsWareOrderTaskBo bo) {
        Map<String, Object> params = bo.getParams();
        LambdaQueryWrapper<WmsWareOrderTask> lqw = Wrappers.lambdaQuery();
        lqw.orderByAsc(WmsWareOrderTask::getId);
        lqw.eq(bo.getOrderId() != null, WmsWareOrderTask::getOrderId, bo.getOrderId());
        lqw.eq(StringUtils.isNotBlank(bo.getOrderSn()), WmsWareOrderTask::getOrderSn, bo.getOrderSn());
        lqw.eq(StringUtils.isNotBlank(bo.getConsignee()), WmsWareOrderTask::getConsignee, bo.getConsignee());
        lqw.eq(StringUtils.isNotBlank(bo.getConsigneeTel()), WmsWareOrderTask::getConsigneeTel, bo.getConsigneeTel());
        lqw.eq(StringUtils.isNotBlank(bo.getDeliveryAddress()), WmsWareOrderTask::getDeliveryAddress, bo.getDeliveryAddress());
        lqw.eq(StringUtils.isNotBlank(bo.getOrderComment()), WmsWareOrderTask::getOrderComment, bo.getOrderComment());
        lqw.eq(bo.getPaymentWay() != null, WmsWareOrderTask::getPaymentWay, bo.getPaymentWay());
        lqw.eq(bo.getTaskStatus() != null, WmsWareOrderTask::getTaskStatus, bo.getTaskStatus());
        lqw.eq(StringUtils.isNotBlank(bo.getOrderBody()), WmsWareOrderTask::getOrderBody, bo.getOrderBody());
        lqw.eq(StringUtils.isNotBlank(bo.getTrackingNo()), WmsWareOrderTask::getTrackingNo, bo.getTrackingNo());
        lqw.eq(bo.getWareId() != null, WmsWareOrderTask::getWareId, bo.getWareId());
        lqw.eq(StringUtils.isNotBlank(bo.getTaskComment()), WmsWareOrderTask::getTaskComment, bo.getTaskComment());
        return lqw;
    }

    /**
     * 新增库存工作单
     *
     * @param bo 库存工作单
     * @return 是否新增成功
     */
    @Override
    public Boolean insertByBo(WmsWareOrderTaskBo bo) {
        WmsWareOrderTask add = MapstructUtils.convert(bo, WmsWareOrderTask.class);
        validEntityBeforeSave(add);
        boolean flag = baseMapper.insert(add) > 0;
        if (flag) {
            bo.setId(add.getId());
        }
        return flag;
    }

    /**
     * 修改库存工作单
     *
     * @param bo 库存工作单
     * @return 是否修改成功
     */
    @Override
    public Boolean updateByBo(WmsWareOrderTaskBo bo) {
        WmsWareOrderTask update = MapstructUtils.convert(bo, WmsWareOrderTask.class);
        validEntityBeforeSave(update);
        return baseMapper.updateById(update) > 0;
    }

    /**
     * 保存前的数据校验
     */
    private void validEntityBeforeSave(WmsWareOrderTask entity){
        //TODO 做一些数据校验,如唯一约束
    }

    /**
     * 校验并批量删除库存工作单信息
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
