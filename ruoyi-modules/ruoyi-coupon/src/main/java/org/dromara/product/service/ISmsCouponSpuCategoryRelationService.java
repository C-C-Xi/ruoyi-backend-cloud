package org.dromara.product.service;

import org.dromara.product.domain.SmsCouponSpuCategoryRelation;
import org.dromara.product.domain.vo.SmsCouponSpuCategoryRelationVo;
import org.dromara.product.domain.bo.SmsCouponSpuCategoryRelationBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 优惠券分类关联Service接口
 *
 * @author LionLi
 * @date 2026-06-05
 */
public interface ISmsCouponSpuCategoryRelationService {

    /**
     * 查询优惠券分类关联
     *
     * @param id 主键
     * @return 优惠券分类关联
     */
    SmsCouponSpuCategoryRelationVo queryById(Long id);

    /**
     * 分页查询优惠券分类关联列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 优惠券分类关联分页列表
     */
    TableDataInfo<SmsCouponSpuCategoryRelationVo> queryPageList(SmsCouponSpuCategoryRelationBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的优惠券分类关联列表
     *
     * @param bo 查询条件
     * @return 优惠券分类关联列表
     */
    List<SmsCouponSpuCategoryRelationVo> queryList(SmsCouponSpuCategoryRelationBo bo);

    /**
     * 新增优惠券分类关联
     *
     * @param bo 优惠券分类关联
     * @return 是否新增成功
     */
    Boolean insertByBo(SmsCouponSpuCategoryRelationBo bo);

    /**
     * 修改优惠券分类关联
     *
     * @param bo 优惠券分类关联
     * @return 是否修改成功
     */
    Boolean updateByBo(SmsCouponSpuCategoryRelationBo bo);

    /**
     * 校验并批量删除优惠券分类关联信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
