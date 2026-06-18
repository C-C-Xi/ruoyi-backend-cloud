package org.dromara.product.service;

import org.dromara.product.domain.PmsSkuInfo;
import org.dromara.product.domain.vo.PmsSkuInfoVo;
import org.dromara.product.domain.bo.PmsSkuInfoBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * sku信息Service接口
 *
 * @author LionLi
 * @date 2026-06-04
 */
public interface IPmsSkuInfoService {

    /**
     * 查询sku信息
     *
     * @param skuId 主键
     * @return sku信息
     */
    PmsSkuInfoVo queryById(Long skuId);

    /**
     * 分页查询sku信息列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return sku信息分页列表
     */
    TableDataInfo<PmsSkuInfoVo> queryPageList(PmsSkuInfoBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的sku信息列表
     *
     * @param bo 查询条件
     * @return sku信息列表
     */
    List<PmsSkuInfoVo> queryList(PmsSkuInfoBo bo);

    /**
     * 新增sku信息
     *
     * @param bo sku信息
     * @return 是否新增成功
     */
    Boolean insertByBo(PmsSkuInfoBo bo);

    /**
     * 修改sku信息
     *
     * @param bo sku信息
     * @return 是否修改成功
     */
    Boolean updateByBo(PmsSkuInfoBo bo);

    /**
     * 校验并批量删除sku信息信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
