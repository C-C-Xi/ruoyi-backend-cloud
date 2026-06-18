package org.dromara.coupon.service;

import org.dromara.coupon.domain.SmsCouponSpuRelation;
import org.dromara.coupon.domain.vo.SmsCouponSpuRelationVo;
import org.dromara.coupon.domain.bo.SmsCouponSpuRelationBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 优惠券与产品关联Service接口
 *
 * @author LionLi
 * @date 2026-06-04
 */
public interface ISmsCouponSpuRelationService {

    /**
     * 查询优惠券与产品关联
     *
     * @param id 主键
     * @return 优惠券与产品关联
     */
    SmsCouponSpuRelationVo queryById(Long id);

    /**
     * 分页查询优惠券与产品关联列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 优惠券与产品关联分页列表
     */
    TableDataInfo<SmsCouponSpuRelationVo> queryPageList(SmsCouponSpuRelationBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的优惠券与产品关联列表
     *
     * @param bo 查询条件
     * @return 优惠券与产品关联列表
     */
    List<SmsCouponSpuRelationVo> queryList(SmsCouponSpuRelationBo bo);

    /**
     * 新增优惠券与产品关联
     *
     * @param bo 优惠券与产品关联
     * @return 是否新增成功
     */
    Boolean insertByBo(SmsCouponSpuRelationBo bo);

    /**
     * 修改优惠券与产品关联
     *
     * @param bo 优惠券与产品关联
     * @return 是否修改成功
     */
    Boolean updateByBo(SmsCouponSpuRelationBo bo);

    /**
     * 校验并批量删除优惠券与产品关联信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
