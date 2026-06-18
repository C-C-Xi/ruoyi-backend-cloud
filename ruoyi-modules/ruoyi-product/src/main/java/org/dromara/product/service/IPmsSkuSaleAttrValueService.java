package org.dromara.product.service;

import org.dromara.product.domain.PmsSkuSaleAttrValue;
import org.dromara.product.domain.vo.PmsSkuSaleAttrValueVo;
import org.dromara.product.domain.bo.PmsSkuSaleAttrValueBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * sku销售属性&值Service接口
 *
 * @author LionLi
 * @date 2026-06-04
 */
public interface IPmsSkuSaleAttrValueService {

    /**
     * 查询sku销售属性&值
     *
     * @param id 主键
     * @return sku销售属性&值
     */
    PmsSkuSaleAttrValueVo queryById(Long id);

    /**
     * 分页查询sku销售属性&值列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return sku销售属性&值分页列表
     */
    TableDataInfo<PmsSkuSaleAttrValueVo> queryPageList(PmsSkuSaleAttrValueBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的sku销售属性&值列表
     *
     * @param bo 查询条件
     * @return sku销售属性&值列表
     */
    List<PmsSkuSaleAttrValueVo> queryList(PmsSkuSaleAttrValueBo bo);

    /**
     * 新增sku销售属性&值
     *
     * @param bo sku销售属性&值
     * @return 是否新增成功
     */
    Boolean insertByBo(PmsSkuSaleAttrValueBo bo);

    /**
     * 修改sku销售属性&值
     *
     * @param bo sku销售属性&值
     * @return 是否修改成功
     */
    Boolean updateByBo(PmsSkuSaleAttrValueBo bo);

    /**
     * 校验并批量删除sku销售属性&值信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
