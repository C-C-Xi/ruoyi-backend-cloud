package org.dromara.product.service;

import org.dromara.product.domain.PmsCategoryBrandRelation;
import org.dromara.product.domain.vo.PmsCategoryBrandRelationVo;
import org.dromara.product.domain.bo.PmsCategoryBrandRelationBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 品牌分类关联Service接口
 *
 * @author LionLi
 * @date 2026-06-04
 */
public interface IPmsCategoryBrandRelationService {

    /**
     * 查询品牌分类关联
     *
     * @param id 主键
     * @return 品牌分类关联
     */
    PmsCategoryBrandRelationVo queryById(Long id);

    /**
     * 分页查询品牌分类关联列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 品牌分类关联分页列表
     */
    TableDataInfo<PmsCategoryBrandRelationVo> queryPageList(PmsCategoryBrandRelationBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的品牌分类关联列表
     *
     * @param bo 查询条件
     * @return 品牌分类关联列表
     */
    List<PmsCategoryBrandRelationVo> queryList(PmsCategoryBrandRelationBo bo);

    /**
     * 新增品牌分类关联
     *
     * @param bo 品牌分类关联
     * @return 是否新增成功
     */
    Boolean insertByBo(PmsCategoryBrandRelationBo bo);

    /**
     * 修改品牌分类关联
     *
     * @param bo 品牌分类关联
     * @return 是否修改成功
     */
    Boolean updateByBo(PmsCategoryBrandRelationBo bo);

    /**
     * 校验并批量删除品牌分类关联信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
