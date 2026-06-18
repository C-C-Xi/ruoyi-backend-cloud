package org.dromara.order.service;

import org.dromara.order.domain.OmsRefundInfo;
import org.dromara.order.domain.vo.OmsRefundInfoVo;
import org.dromara.order.domain.bo.OmsRefundInfoBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 退款信息Service接口
 *
 * @author LionLi
 * @date 2026-06-04
 */
public interface IOmsRefundInfoService {

    /**
     * 查询退款信息
     *
     * @param id 主键
     * @return 退款信息
     */
    OmsRefundInfoVo queryById(Long id);

    /**
     * 分页查询退款信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 退款信息分页列表
     */
    TableDataInfo<OmsRefundInfoVo> queryPageList(OmsRefundInfoBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的退款信息列表
     *
     * @param bo 查询条件
     * @return 退款信息列表
     */
    List<OmsRefundInfoVo> queryList(OmsRefundInfoBo bo);

    /**
     * 新增退款信息
     *
     * @param bo 退款信息
     * @return 是否新增成功
     */
    Boolean insertByBo(OmsRefundInfoBo bo);

    /**
     * 修改退款信息
     *
     * @param bo 退款信息
     * @return 是否修改成功
     */
    Boolean updateByBo(OmsRefundInfoBo bo);

    /**
     * 校验并批量删除退款信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
