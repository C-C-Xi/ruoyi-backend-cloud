package org.dromara.product.service;

import org.dromara.product.domain.SmsSkuFullReduction;
import org.dromara.product.domain.vo.SmsSkuFullReductionVo;
import org.dromara.product.domain.bo.SmsSkuFullReductionBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 商品满减信息Service接口
 *
 * @author LionLi
 * @date 2026-06-05
 */
public interface ISmsSkuFullReductionService {

    /**
     * 查询商品满减信息
     *
     * @param id 主键
     * @return 商品满减信息
     */
    SmsSkuFullReductionVo queryById(Long id);

    /**
     * 分页查询商品满减信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 商品满减信息分页列表
     */
    TableDataInfo<SmsSkuFullReductionVo> queryPageList(SmsSkuFullReductionBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的商品满减信息列表
     *
     * @param bo 查询条件
     * @return 商品满减信息列表
     */
    List<SmsSkuFullReductionVo> queryList(SmsSkuFullReductionBo bo);

    /**
     * 新增商品满减信息
     *
     * @param bo 商品满减信息
     * @return 是否新增成功
     */
    Boolean insertByBo(SmsSkuFullReductionBo bo);

    /**
     * 修改商品满减信息
     *
     * @param bo 商品满减信息
     * @return 是否修改成功
     */
    Boolean updateByBo(SmsSkuFullReductionBo bo);

    /**
     * 校验并批量删除商品满减信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
