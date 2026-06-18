package org.dromara.product.service;

import org.dromara.product.domain.SmsCoupon;
import org.dromara.product.domain.vo.SmsCouponVo;
import org.dromara.product.domain.bo.SmsCouponBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 优惠券信息Service接口
 *
 * @author LionLi
 * @date 2026-06-05
 */
public interface ISmsCouponService {

    /**
     * 查询优惠券信息
     *
     * @param id 主键
     * @return 优惠券信息
     */
    SmsCouponVo queryById(Long id);

    /**
     * 分页查询优惠券信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 优惠券信息分页列表
     */
    TableDataInfo<SmsCouponVo> queryPageList(SmsCouponBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的优惠券信息列表
     *
     * @param bo 查询条件
     * @return 优惠券信息列表
     */
    List<SmsCouponVo> queryList(SmsCouponBo bo);

    /**
     * 新增优惠券信息
     *
     * @param bo 优惠券信息
     * @return 是否新增成功
     */
    Boolean insertByBo(SmsCouponBo bo);

    /**
     * 修改优惠券信息
     *
     * @param bo 优惠券信息
     * @return 是否修改成功
     */
    Boolean updateByBo(SmsCouponBo bo);

    /**
     * 校验并批量删除优惠券信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
