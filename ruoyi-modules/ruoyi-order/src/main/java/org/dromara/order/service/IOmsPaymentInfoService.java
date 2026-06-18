package org.dromara.order.service;

import org.dromara.order.domain.OmsPaymentInfo;
import org.dromara.order.domain.vo.OmsPaymentInfoVo;
import org.dromara.order.domain.bo.OmsPaymentInfoBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 支付信息Service接口
 *
 * @author LionLi
 * @date 2026-06-04
 */
public interface IOmsPaymentInfoService {

    /**
     * 查询支付信息
     *
     * @param id 主键
     * @return 支付信息
     */
    OmsPaymentInfoVo queryById(Long id);

    /**
     * 分页查询支付信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 支付信息分页列表
     */
    TableDataInfo<OmsPaymentInfoVo> queryPageList(OmsPaymentInfoBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的支付信息列表
     *
     * @param bo 查询条件
     * @return 支付信息列表
     */
    List<OmsPaymentInfoVo> queryList(OmsPaymentInfoBo bo);

    /**
     * 新增支付信息
     *
     * @param bo 支付信息
     * @return 是否新增成功
     */
    Boolean insertByBo(OmsPaymentInfoBo bo);

    /**
     * 修改支付信息
     *
     * @param bo 支付信息
     * @return 是否修改成功
     */
    Boolean updateByBo(OmsPaymentInfoBo bo);

    /**
     * 校验并批量删除支付信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
