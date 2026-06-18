package org.dromara.order.service;

import org.dromara.order.domain.OmsOrderReturnReason;
import org.dromara.order.domain.vo.OmsOrderReturnReasonVo;
import org.dromara.order.domain.bo.OmsOrderReturnReasonBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 退货原因Service接口
 *
 * @author LionLi
 * @date 2026-06-04
 */
public interface IOmsOrderReturnReasonService {

    /**
     * 查询退货原因
     *
     * @param id 主键
     * @return 退货原因
     */
    OmsOrderReturnReasonVo queryById(Long id);

    /**
     * 分页查询退货原因列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 退货原因分页列表
     */
    TableDataInfo<OmsOrderReturnReasonVo> queryPageList(OmsOrderReturnReasonBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的退货原因列表
     *
     * @param bo 查询条件
     * @return 退货原因列表
     */
    List<OmsOrderReturnReasonVo> queryList(OmsOrderReturnReasonBo bo);

    /**
     * 新增退货原因
     *
     * @param bo 退货原因
     * @return 是否新增成功
     */
    Boolean insertByBo(OmsOrderReturnReasonBo bo);

    /**
     * 修改退货原因
     *
     * @param bo 退货原因
     * @return 是否修改成功
     */
    Boolean updateByBo(OmsOrderReturnReasonBo bo);

    /**
     * 校验并批量删除退货原因信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
