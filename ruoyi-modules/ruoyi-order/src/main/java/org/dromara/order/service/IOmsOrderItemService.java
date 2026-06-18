package org.dromara.order.service;

import org.dromara.order.domain.OmsOrderItem;
import org.dromara.order.domain.vo.OmsOrderItemVo;
import org.dromara.order.domain.bo.OmsOrderItemBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 订单项信息Service接口
 *
 * @author LionLi
 * @date 2026-06-04
 */
public interface IOmsOrderItemService {

    /**
     * 查询订单项信息
     *
     * @param id 主键
     * @return 订单项信息
     */
    OmsOrderItemVo queryById(Long id);

    /**
     * 分页查询订单项信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 订单项信息分页列表
     */
    TableDataInfo<OmsOrderItemVo> queryPageList(OmsOrderItemBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的订单项信息列表
     *
     * @param bo 查询条件
     * @return 订单项信息列表
     */
    List<OmsOrderItemVo> queryList(OmsOrderItemBo bo);

    /**
     * 新增订单项信息
     *
     * @param bo 订单项信息
     * @return 是否新增成功
     */
    Boolean insertByBo(OmsOrderItemBo bo);

    /**
     * 修改订单项信息
     *
     * @param bo 订单项信息
     * @return 是否修改成功
     */
    Boolean updateByBo(OmsOrderItemBo bo);

    /**
     * 校验并批量删除订单项信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
