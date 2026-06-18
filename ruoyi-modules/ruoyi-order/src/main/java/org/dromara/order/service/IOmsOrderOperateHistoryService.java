package org.dromara.order.service;

import org.dromara.order.domain.OmsOrderOperateHistory;
import org.dromara.order.domain.vo.OmsOrderOperateHistoryVo;
import org.dromara.order.domain.bo.OmsOrderOperateHistoryBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 订单操作历史记录Service接口
 *
 * @author LionLi
 * @date 2026-06-04
 */
public interface IOmsOrderOperateHistoryService {

    /**
     * 查询订单操作历史记录
     *
     * @param id 主键
     * @return 订单操作历史记录
     */
    OmsOrderOperateHistoryVo queryById(Long id);

    /**
     * 分页查询订单操作历史记录列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 订单操作历史记录分页列表
     */
    TableDataInfo<OmsOrderOperateHistoryVo> queryPageList(OmsOrderOperateHistoryBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的订单操作历史记录列表
     *
     * @param bo 查询条件
     * @return 订单操作历史记录列表
     */
    List<OmsOrderOperateHistoryVo> queryList(OmsOrderOperateHistoryBo bo);

    /**
     * 新增订单操作历史记录
     *
     * @param bo 订单操作历史记录
     * @return 是否新增成功
     */
    Boolean insertByBo(OmsOrderOperateHistoryBo bo);

    /**
     * 修改订单操作历史记录
     *
     * @param bo 订单操作历史记录
     * @return 是否修改成功
     */
    Boolean updateByBo(OmsOrderOperateHistoryBo bo);

    /**
     * 校验并批量删除订单操作历史记录信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
