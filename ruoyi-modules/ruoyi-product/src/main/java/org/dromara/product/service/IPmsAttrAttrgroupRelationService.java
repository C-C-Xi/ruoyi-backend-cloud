package org.dromara.product.service;

import org.dromara.product.domain.PmsAttrAttrgroupRelation;
import org.dromara.product.domain.vo.PmsAttrAttrgroupRelationVo;
import org.dromara.product.domain.bo.PmsAttrAttrgroupRelationBo;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.mybatis.core.page.PageQuery;

import java.util.Collection;
import java.util.List;

/**
 * 属性&属性分组关联Service接口
 *
 * @author LionLi
 * @date 2026-06-04
 */
public interface IPmsAttrAttrgroupRelationService {

    /**
     * 查询属性&属性分组关联
     *
     * @param id 主键
     * @return 属性&属性分组关联
     */
    PmsAttrAttrgroupRelationVo queryById(Long id);

    /**
     * 分页查询属性&属性分组关联列表
     *
     * @param bo        查询条件
     * @param pageQuery 分页参数
     * @return 属性&属性分组关联分页列表
     */
    TableDataInfo<PmsAttrAttrgroupRelationVo> queryPageList(PmsAttrAttrgroupRelationBo bo, PageQuery pageQuery);

    /**
     * 查询符合条件的属性&属性分组关联列表
     *
     * @param bo 查询条件
     * @return 属性&属性分组关联列表
     */
    List<PmsAttrAttrgroupRelationVo> queryList(PmsAttrAttrgroupRelationBo bo);

    /**
     * 新增属性&属性分组关联
     *
     * @param bo 属性&属性分组关联
     * @return 是否新增成功
     */
    Boolean insertByBo(PmsAttrAttrgroupRelationBo bo);

    /**
     * 修改属性&属性分组关联
     *
     * @param bo 属性&属性分组关联
     * @return 是否修改成功
     */
    Boolean updateByBo(PmsAttrAttrgroupRelationBo bo);

    /**
     * 校验并批量删除属性&属性分组关联信息
     *
     * @param ids     待删除的主键集合
     * @param isValid 是否进行有效性校验
     * @return 是否删除成功
     */
    Boolean deleteWithValidByIds(Collection<Long> ids, Boolean isValid);
}
